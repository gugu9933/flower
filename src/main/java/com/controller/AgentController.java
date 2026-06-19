package com.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.service.OllamaAgentService;
import com.utils.R;

@RestController
@RequestMapping("/api/agent")
public class AgentController {

    @Autowired
    private OllamaAgentService agentService;

    @com.annotation.IgnoreAuth
    @RequestMapping("/chat")
    public R chat(@RequestBody Map<String, String> body, HttpServletRequest request) {
        Long userId = resolveUserId(request);
        String message = body.get("message");
        String sessionId = body.get("sessionId");

        if (StringUtils.isBlank(message)) {
            return R.error("消息不能为空");
        }

        String reply = agentService.chat(userId, sessionId, message);
        Map<String, Object> data = new HashMap<String, Object>();
        data.put("reply", reply);
        data.put("sessionId", sessionId);
        return R.ok().put("data", data);
    }

    @com.annotation.IgnoreAuth
    @RequestMapping("/recommend")
    public R recommend(@RequestBody Map<String, String> params) {
        String occasion = params.getOrDefault("occasion", "");
        String budget = params.getOrDefault("budget", "");
        String preference = params.getOrDefault("preference", "");

        Map<String, Object> result = agentService.recommendFlowers(occasion, budget, preference);
        return R.ok().put("data", result);
    }

    @com.annotation.IgnoreAuth
    @GetMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter chatStream(@RequestParam String message,
                                 @RequestParam String sessionId,
                                 HttpServletRequest request) {
        Long userId = resolveUserId(request);
        SseEmitter emitter = new SseEmitter(120000L);
        agentService.chatStream(userId, sessionId, message, emitter);
        return emitter;
    }

    private Long resolveUserId(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getSession().getAttribute("userId");
            return userId != null ? userId : 1L;
        } catch (Exception e) {
            return 1L;
        }
    }
}
