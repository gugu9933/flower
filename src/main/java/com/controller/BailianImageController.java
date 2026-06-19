package com.controller;

import java.util.*;
import javax.servlet.http.HttpServletRequest;

import com.annotation.IgnoreAuth;
import com.service.BailianImageService;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bailian")
public class BailianImageController {
    @Autowired
    private BailianImageService bailianImageService;

    /**
     * 生成花卉图片
     */
    @IgnoreAuth
    @RequestMapping("/generate")
    public R generate(@RequestBody Map<String, String> body, HttpServletRequest request) {
        String prompt = body.get("prompt");
        String style = body.getOrDefault("style", "写实");
        String size = body.getOrDefault("size", "1024x1024");
        
        if (prompt == null || prompt.trim().isEmpty()) {
            return R.error("请输入图片描述");
        }
        
        // 添加花卉主题前缀
        String fullPrompt = "花卉主题：" + prompt + "，高清，精美，细节丰富";
        
        Long userId = null;
        try {
            userId = (Long) request.getSession().getAttribute("userId");
        } catch (Exception e) {}
        
        Map<String, Object> result = bailianImageService.generateImage(fullPrompt, style, size, userId);
        return R.ok().put("data", result);
    }

    /**
     * 生成历史
     */
    @RequestMapping("/history")
    public R history(HttpServletRequest request) {
        Long userId = (Long) request.getSession().getAttribute("userId");
        if (userId == null) {
            return R.error("请先登录");
        }
        List<Map<String, Object>> history = bailianImageService.getHistory(userId);
        return R.ok().put("data", history);
    }
}