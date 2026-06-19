package com.service;

import java.util.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.InputStream;
import java.net.URL;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

@Service
public class BailianImageService {

    private static final String DEMO_IMAGE_1 = "/wangshangchaoshi/upload/real/rose/rose-1.jpg";
    private static final String DEMO_IMAGE_2 = "/wangshangchaoshi/upload/real/tulip/tulip-1.jpg";

    @Value("${bailian.api-key:demo-key}")
    private String apiKey;

    @Value("${bailian.endpoint:https://dashscope.aliyuncs.com/api/v1/services/aigc/text2image/image-synthesis}")
    private String endpoint;

    /**
     * 鏍规嵁鏂囧瓧鎻忚堪鐢熸垚鑺卞崏鍥剧墖
     */
    public Map<String, Object> generateImage(String prompt, String style, String size, Long userId) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            Map<String, Object> input = new HashMap<>();
            input.put("prompt", prompt);
            
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("size", size);
            parameters.put("n", 1);
            
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "wanx-v1");
            requestBody.put("input", input);
            requestBody.put("parameters", parameters);
            
            String jsonBody = JSON.toJSONString(requestBody);
            
            if ("demo-key".equals(apiKey) || apiKey == null || apiKey.isEmpty()) {
                result.put("status", "success");
                result.put("message", "AI鍥剧墖鐢熸垚鍔熻兘闇€瑕侀厤缃樋閲屼簯鐧剧偧API Key锛堟ā鎷熸ā寮忥級");
                result.put("images", Arrays.asList(DEMO_IMAGE_1, DEMO_IMAGE_2));
                return result;
            }
            
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .header("X-DashScope-Async", "enable")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();
            
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject respJson = JSON.parseObject(response.body());
            
            if (respJson.containsKey("output")) {
                JSONObject output = respJson.getJSONObject("output");
                String taskId = respJson.getString("request_id");
                
                if (output.containsKey("task_status")) {
                    result.put("status", "pending");
                    result.put("taskId", taskId);
                    result.put("message", "鍥剧墖姝ｅ湪鐢熸垚涓紝璇风◢鍊?..");
                    
                    String taskStatus = pollTaskStatus(taskId);
                    if ("SUCCEEDED".equals(taskStatus)) {
                        result.put("status", "success");
                        result.put("images", fetchTaskResults(taskId));
                    }
                } else {
                    JSONArray results = output.getJSONArray("results");
                    List<String> images = new ArrayList<>();
                    for (int i = 0; i < results.size(); i++) {
                        JSONObject imgResult = results.getJSONObject(i);
                        String imgUrl = imgResult.getString("url");
                        if (imgUrl != null) {
                            String localPath = downloadImage(imgUrl);
                            images.add(localPath);
                        }
                    }
                    result.put("status", "success");
                    result.put("images", images.isEmpty() ? Arrays.asList(DEMO_IMAGE_1) : images);
                }
            } else {
                result.put("status", "error");
                result.put("message", "鍥剧墖鐢熸垚澶辫触: " + respJson.getString("message"));
                result.put("images", Arrays.asList(DEMO_IMAGE_1));
            }
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "AI鐢熷浘鏈嶅姟鏆傛椂涓嶅彲鐢? " + e.getMessage());
            result.put("images", Arrays.asList(DEMO_IMAGE_1));
        }
        
        return result;
    }
    
    /**
     * 鏌ヨ寮傛浠诲姟鐘舵€?
     */
    private String pollTaskStatus(String taskId) {
        try {
            for (int i = 0; i < 10; i++) {
                Thread.sleep(3000);
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://dashscope.aliyuncs.com/api/v1/tasks/" + taskId))
                    .header("Authorization", "Bearer " + apiKey)
                    .GET()
                    .build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                JSONObject resp = JSON.parseObject(response.body());
                String status = resp.getJSONObject("output").getString("task_status");
                if ("SUCCEEDED".equals(status) || "FAILED".equals(status)) {
                    return status;
                }
            }
        } catch (Exception e) {}
        return "TIMEOUT";
    }
    
    /**
     * 鑾峰彇浠诲姟缁撴灉
     */
    private List<String> fetchTaskResults(String taskId) {
        List<String> images = new ArrayList<>();
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://dashscope.aliyuncs.com/api/v1/tasks/" + taskId))
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONObject resp = JSON.parseObject(response.body());
            JSONArray results = resp.getJSONObject("output").getJSONArray("results");
            for (int i = 0; i < results.size(); i++) {
                String imgUrl = results.getJSONObject(i).getString("url");
                if (imgUrl != null) {
                    String localPath = downloadImage(imgUrl);
                    images.add(localPath);
                }
            }
        } catch (Exception e) {}
        return images;
    }
    
    /**
     * 涓嬭浇鍥剧墖鍒版湰鍦?
     */
    private String downloadImage(String imageUrl) {
        try {
            String fileName = "ai_gen_" + System.currentTimeMillis() + ".jpg";
            Path targetDir = Paths.get("src/main/resources/static/upload/");
            if (!Files.exists(targetDir)) {
                Files.createDirectories(targetDir);
            }
            Path targetPath = targetDir.resolve(fileName);
            
            URL url = new URL(imageUrl);
            try (InputStream in = url.openStream()) {
                Files.copy(in, targetPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
            return "/wangshangchaoshi/static/upload/" + fileName;
        } catch (Exception e) {
            return DEMO_IMAGE_1;
        }
    }

    /**
     * 鑾峰彇鍘嗗彶璁板綍
     */
    public List<Map<String, Object>> getHistory(Long userId) {
        return new ArrayList<>();
    }
}
