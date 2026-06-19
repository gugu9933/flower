package com.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.FlowerChatMessageEntity;
import com.entity.FlowerChatSessionEntity;
import com.entity.ShangpinxinxiEntity;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class OllamaAgentService {

    private static final Logger log = LoggerFactory.getLogger(OllamaAgentService.class);

    @Value("${ollama.host:http://localhost:11434}")
    private String ollamaHost;

    @Value("${ollama.model:qwen2.5:7b}")
    private String modelName;

    @Autowired
    private RagService ragService;

    @Autowired
    private ShangpinxinxiService shangpinxinxiService;

    @Autowired
    private com.dao.FlowerChatSessionDao sessionDao;

    @Autowired
    private com.dao.FlowerChatMessageDao messageDao;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * 处理用户消息，返回AI回复
     */
    public String chat(Long userId, String sessionIdStr, String userMessage) {
        try {
            // 确保会话存在
            Long sessionId = ensureSession(userId, sessionIdStr);

            // 保存用户消息
            saveMessage(sessionId, "user", userMessage);

            // Step 1: 意图识别
            String intent = recognizeIntent(userMessage);

            // Step 2: 根据意图路由
            String context = "";
            switch (intent) {
                case "FLOWER_RECOMMEND":
                    context = ragService.retrieveContext(userMessage);
                    break;
                case "FLOWER_QUERY":
                    context = queryFlowerInfo(userMessage);
                    break;
                case "ORDER_QUERY":
                    context = "";
                    break;
                case "GENERAL_CHAT":
                    context = "";
                    break;
            }

            // Step 3: 构建Prompt，调用Ollama
            String prompt = buildPrompt(intent, context, userMessage);
            String reply = callOllama(prompt);

            // 保存AI回复
            saveMessage(sessionId, "assistant", reply);

            return reply;
        } catch (Exception e) {
            log.error("AI对话处理失败: {}", e.getMessage());
            return getFallbackReply(userMessage);
        }
    }

    /**
     * 流式对话
     */
    public void chatStream(Long userId, String sessionIdStr, String userMessage, SseEmitter emitter) {
        try {
            String reply = chat(userId, sessionIdStr, userMessage);
            emitter.send(SseEmitter.event().data(reply));
            emitter.complete();
        } catch (IOException e) {
            log.error("SSE发送失败", e);
            emitter.completeWithError(e);
        }
    }

    /**
     * 花卉智能推荐
     */
    public Map<String, Object> recommendFlowers(String occasion, String budget, String preference) {
        Map<String, Object> result = new HashMap<>();

        // 构建检索query
        StringBuilder queryBuilder = new StringBuilder();
        if (StringUtils.isNotBlank(occasion)) queryBuilder.append("场合：").append(occasion).append(" ");
        if (StringUtils.isNotBlank(budget)) queryBuilder.append("预算：").append(budget).append(" ");
        if (StringUtils.isNotBlank(preference)) queryBuilder.append("偏好：").append(preference).append(" ");
        queryBuilder.append("推荐花卉");

        String context = ragService.retrieveContext(queryBuilder.toString(), 5);
        result.put("context", context);

        // 查询符合条件的商品
        EntityWrapper<ShangpinxinxiEntity> wrapper = new EntityWrapper<>();
        if (StringUtils.isNotBlank(preference)) {
            wrapper.like("shangpinfenlei", preference);
        }
        List<ShangpinxinxiEntity> allProducts = shangpinxinxiService.selectList(wrapper);
        List<Map<String, Object>> matches = new ArrayList<>();
        for (ShangpinxinxiEntity p : allProducts) {
            if (isInBudget(p.getPrice(), budget)) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", p.getId());
                item.put("name", p.getShangpinmingcheng());
                item.put("price", p.getPrice());
                item.put("category", p.getShangpinfenlei());
                item.put("image", p.getTupian());
                matches.add(item);
            }
        }
        result.put("products", matches);

        // 如果数据库没有匹配商品，用知识库结果补充
        if (matches.isEmpty()) {
            List<Map<String, Object>> fallbackProducts = new ArrayList<>();
            for (ShangpinxinxiEntity p : shangpinxinxiService.selectList(new EntityWrapper<>())) {
                if (isInBudget(p.getPrice(), budget)) {
                    Map<String, Object> item = new HashMap<>();
                    item.put("id", p.getId());
                    item.put("name", p.getShangpinmingcheng());
                    item.put("price", p.getPrice());
                    item.put("category", p.getShangpinfenlei());
                    item.put("image", p.getTupian());
                    fallbackProducts.add(item);
                }
            }
            result.put("products", fallbackProducts);
        }

        return result;
    }

    private String recognizeIntent(String message) {
        if (matches(message, "推荐|适合|送|场合|搭配|选.*花|哪种|什么花|建议|帮我选")) {
            return "FLOWER_RECOMMEND";
        }
        if (matches(message, "价格|多少钱|库存|有货|详情|介绍|养护|怎么养|花语|寓意")) {
            return "FLOWER_QUERY";
        }
        if (matches(message, "订单|物流|配送|什么时候到|查.*单|退货")) {
            return "ORDER_QUERY";
        }
        return "GENERAL_CHAT";
    }

    private boolean matches(String message, String pattern) {
        return Pattern.compile(pattern).matcher(message).find();
    }

    private String buildPrompt(String intent, String context, String question) {
        StringBuilder sb = new StringBuilder();
        sb.append("你是一个专业的花店AI助手，名叫「花小助」。");
        sb.append("你需要帮助客户选择合适的花卉、解答花卉问题。");
        sb.append("请用热情、专业的语气回复，回复简短精炼。\n\n");

        if (!context.isEmpty()) {
            sb.append("【参考信息】\n");
            sb.append(context).append("\n\n");
        }

        sb.append("【用户问题】\n");
        sb.append(question).append("\n\n");
        sb.append("【你的回答】");
        return sb.toString();
    }

    private String callOllama(String prompt) {
        try {
            Map<String, Object> request = new HashMap<>();
            request.put("model", modelName);
            request.put("prompt", prompt);
            request.put("stream", false);
            request.put("temperature", 0.7);
            request.put("max_tokens", 2048);

            Map response = restTemplate.postForObject(
                ollamaHost + "/api/generate", request, Map.class);

            if (response != null && response.get("response") != null) {
                return response.get("response").toString();
            }
        } catch (Exception e) {
            log.error("Ollama调用失败: {}", e.getMessage());
        }
        return "抱歉，AI服务暂时不可用，请稍后再试。不过我可以基于知识库为您推荐：\n\n" +
               "您可以通过「花卉选择平台」页面，根据场合、预算和偏好来筛选合适的花卉。\n" +
               "常见推荐：\n" +
               "• 表白/求婚 → 红玫瑰🌹（热烈的爱）\n" +
               "• 母亲节 → 康乃馨💐（感恩母爱）\n" +
               "• 生日/朋友 → 向日葵🌻（阳光快乐）\n" +
               "• 婚礼 → 白百合💮（百年好合）\n" +
               "• 道歉 → 粉玫瑰🌸（温柔歉意）\n" +
               "• 日常装饰 → 薰衣草💜（浪漫宁静）";
    }

    private String queryFlowerInfo(String message) {
        List<ShangpinxinxiEntity> flowers = shangpinxinxiService.selectList(new EntityWrapper<>());
        StringBuilder sb = new StringBuilder();
        for (ShangpinxinxiEntity f : flowers) {
            if (f.getShangpinmingcheng() != null && message.contains(f.getShangpinmingcheng())) {
                sb.append(String.format("- %s：¥%.2f，分类：%s\n",
                    f.getShangpinmingcheng(), f.getPrice(), f.getShangpinfenlei()));
            }
        }
        return sb.length() > 0 ? sb.toString() : "未找到相关花卉信息。";
    }

    private boolean isInBudget(Float price, String budgetRange) {
        if (price == null || StringUtils.isBlank(budgetRange)) return true;
        if ("0-50".equals(budgetRange)) return price <= 50;
        if ("50-100".equals(budgetRange)) return price > 50 && price <= 100;
        if ("100-200".equals(budgetRange)) return price > 100 && price <= 200;
        if ("200+".equals(budgetRange)) return price > 200;
        return true;
    }

    private Long ensureSession(Long userId, String sessionIdStr) {
        Long sessionId = null;
        try { sessionId = Long.valueOf(sessionIdStr); } catch (Exception ignored) {}

        if (sessionId != null) {
            FlowerChatSessionEntity session = sessionDao.selectById(sessionId);
            if (session != null) {
                session.setUpdateTime(new Date());
                sessionDao.updateById(session);
                return sessionId;
            }
        }

        // 创建新会话
        FlowerChatSessionEntity newSession = new FlowerChatSessionEntity();
        newSession.setUserId(userId);
        newSession.setSessionTitle("新对话");
        newSession.setCreateTime(new Date());
        newSession.setUpdateTime(new Date());
        sessionDao.insert(newSession);
        return newSession.getId();
    }

    private String getFallbackReply(String message) {
        if (message == null) message = "";
        if (message.contains("推荐") || message.contains("送") || message.contains("选")) {
            return "您可以通过「花卉选择平台」页面，根据场合、预算和偏好来筛选合适的花卉。\n\n" +
                   "常见推荐：\n" +
                   "• 表白/求婚 → 红玫瑰🌹（热烈的爱）\n" +
                   "• 母亲节 → 康乃馨💐（感恩母爱）\n" +
                   "• 生日/朋友 → 向日葵🌻（阳光快乐）\n" +
                   "• 婚礼 → 白百合💮（百年好合）\n" +
                   "• 道歉 → 粉玫瑰🌸（温柔歉意）";
        }
        if (message.contains("养护") || message.contains("怎么养")) {
            return "鲜花养护小贴士：\n" +
                   "1. 收到花后及时剪根（45度斜剪）\n" +
                   "2. 去除浸入水中的叶片\n" +
                   "3. 每天换水，保持水质清洁\n" +
                   "4. 远离水果和阳光直射\n" +
                   "5. 可加少量鲜花保鲜剂";
        }
        if (message.contains("玫瑰")) {
            return "玫瑰是爱情与浪漫的经典象征。红玫瑰代表热烈的爱，粉玫瑰代表初恋与感动，白玫瑰代表纯洁与尊敬。";
        }
        if (message.contains("百合")) {
            return "百合花象征纯洁与高雅，花语是百年好合。适合在婚礼、探望病人等场合赠送。";
        }
        return "感谢您的咨询！建议您访问「智能选花」页面获取精准推荐，或查看「花卉科普」了解更多知识。";
    }

    private void saveMessage(Long sessionId, String role, String content) {
        FlowerChatMessageEntity msg = new FlowerChatMessageEntity();
        msg.setSessionId(sessionId);
        msg.setRole(role);
        msg.setContent(content);
        msg.setCreateTime(new Date());
        messageDao.insert(msg);
    }
}