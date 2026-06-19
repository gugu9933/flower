package com.controller;

import com.annotation.IgnoreAuth;
import com.service.OllamaAgentService;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * 管理端智能助手接口
 */
@RestController
@RequestMapping("/api/admin/agent")
public class AdminAgentController {

    @Autowired
    private OllamaAgentService agentService;

    /**
     * 管理端AI对话
     */
    @RequestMapping("/chat")
    public R chat(@RequestBody Map<String, String> body, HttpServletRequest request) {
        Long userId;
        try {
            userId = (Long) request.getSession().getAttribute("userId");
        } catch (Exception e) {
            return R.error("请先登录管理端");
        }
        String message = body.get("message");
        String sessionId = body.get("sessionId");

        if (message == null || message.trim().isEmpty()) {
            return R.error("消息不能为空");
        }

        // 构建管理端专用提示
        String adminPrompt = "你是一个电商管理系统助手-花小助管理版,帮助管理员分析销售数据、回答系统操作问题。"
                + "请用中文简洁回复。用户问题：" + message;

        try {
            String reply = agentService.chat(userId, sessionId + "_admin", adminPrompt);
            Map<String, Object> data = new HashMap<>();
            data.put("reply", reply);
            data.put("sessionId", sessionId);
            return R.ok().put("data", data);
        } catch (Exception e) {
            // Ollama不可用时的规则引擎回退
            String reply = fallbackRuleEngine(message);
            Map<String, Object> data = new HashMap<>();
            data.put("reply", reply);
            data.put("sessionId", sessionId);
            return R.ok().put("data", data);
        }
    }

    /**
     * 获取快捷统计数据
     */
    @RequestMapping("/stats")
    public R getQuickStats(HttpServletRequest request) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("message", "管理端数据统计功能可用。请使用具体查询获取数据。");
        return R.ok().put("data", stats);
    }

    /**
     * 离线规则引擎回退
     */
    private String fallbackRuleEngine(String query) {
        if (query == null) return "请输入您的问题。";

        String q = query.toLowerCase();

        if (q.contains("销售") || q.contains("概况") || q.contains("今日")) {
            return "📊 销售概况：\n系统正常运行中。您可以在「订单管理」中查看详细订单数据，在首页仪表盘查看销售趋势图表。\n\n建议操作：\n• 查看「订单管理 → 已支付订单」处理待发货订单\n• 查看首页仪表盘了解最新销售趋势";
        }
        if (q.contains("热门") || q.contains("top") || q.contains("排名")) {
            return "🏆 热门花卉：\n您可以在「花卉选择平台」页面查看热门花卉排名。\n\n管理端建议：\n• 关注热门商品库存是否充足\n• 调整热门商品展示优先级";
        }
        if (q.contains("库存") || q.contains("预警")) {
            return "⚠️ 库存预警：\n请在「商品管理 → 鲜花信息」中查看各商品销量数据，及时补充库存。\n\n关注指标：\n• 销量高的商品库存\n• 季节性鲜花的备货";
        }
        if (q.contains("用户") || q.contains("会员")) {
            return "👤 用户管理：\n您可以在「用户管理 → 用户」中查看所有注册用户的信息和行为数据。";
        }
        if (q.contains("订单") || q.contains("待处理")) {
            return "📦 订单管理：\n• 已支付订单 → 待发货\n• 已发货订单 → 待确认收货\n• 请及时处理待发货订单";
        }

        return "感谢您的提问！我是花小助·管理版，可以帮您：\n"
                + "• 📊 查看「今日销售概况」\n"
                + "• 🏆 了解「热门花卉TOP10」\n"
                + "• ⚠️ 关注「库存预警」信息\n"
                + "• 📦 查看「待处理订单」\n"
                + "• 👤 管理「用户信息」\n\n"
                + "请具体描述您想了解的内容。";
    }
}