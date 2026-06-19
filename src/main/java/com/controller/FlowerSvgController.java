package com.controller;

import com.annotation.IgnoreAuth;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 花卉SVG图片动态生成控制器
 * 为每种花卉生成独一无二的SVG图片，解决图片资源无效问题
 */
@RestController
@RequestMapping("flower_svg")
public class FlowerSvgController {

    private static final Map<Integer, String[]> FLOWER_COLORS = new HashMap<>();
    static {
        FLOWER_COLORS.put(1, new String[]{"#E53935", "#FFCDD2", "红玫瑰"});    // 红玫瑰
        FLOWER_COLORS.put(2, new String[]{"#FFFFFF", "#E8EAF6", "白百合"});    // 百合
        FLOWER_COLORS.put(3, new String[]{"#F48FB1", "#FCE4EC", "康乃馨"});    // 康乃馨
        FLOWER_COLORS.put(4, new String[]{"#FFB300", "#FFF8E1", "向日葵"});    // 向日葵
        FLOWER_COLORS.put(5, new String[]{"#CE93D8", "#F3E5F5", "郁金香"});    // 郁金香
        FLOWER_COLORS.put(6, new String[]{"#F8BBD0", "#FCE4EC", "满天星"});    // 满天星
        FLOWER_COLORS.put(7, new String[]{"#F06292", "#FCE4EC", "粉玫瑰"});    // 粉玫瑰
        FLOWER_COLORS.put(8, new String[]{"#FAFAFA", "#E8EAF6", "白百合花球"}); // 白百合花球
        FLOWER_COLORS.put(9, new String[]{"#7E57C2", "#EDE7F6", "薰衣草"});    // 薰衣草
        FLOWER_COLORS.put(10, new String[]{"#FF7043", "#FBE9E7", "混合花盒"});  // 混合花盒
        FLOWER_COLORS.put(11, new String[]{"#5C6BC0", "#E8EAF6", "勿忘我"});    // 勿忘我
        FLOWER_COLORS.put(12, new String[]{"#EC407A", "#FCE4EC", "牡丹"});     // 牡丹
        FLOWER_COLORS.put(13, new String[]{"#1565C0", "#E3F2FD", "蓝色妖姬"});   // 蓝色妖姬
        FLOWER_COLORS.put(14, new String[]{"#42A5F5", "#E3F2FD", "绣球花"});   // 绣球花
        FLOWER_COLORS.put(15, new String[]{"#FFEE58", "#FFFDE7", "雏菊"});     // 雏菊
        FLOWER_COLORS.put(16, new String[]{"#AB47BC", "#F3E5F5", "蝴蝶兰"});    // 蝴蝶兰
        FLOWER_COLORS.put(17, new String[]{"#F48FB1", "#FCE4EC", "粉色满天星"}); // 粉色满天星
        FLOWER_COLORS.put(18, new String[]{"#C62828", "#FFEBEE", "红玫瑰礼盒"}); // 红玫瑰礼盒
        FLOWER_COLORS.put(19, new String[]{"#FFD54F", "#FFF8E1", "永生花"});    // 永生花
        FLOWER_COLORS.put(20, new String[]{"#7986CB", "#E8EAF6", "桔梗"});     // 桔梗
        FLOWER_COLORS.put(21, new String[]{"#E53935", "#FFEBEE", "红玫瑰单支"}); // 红玫瑰单支
        FLOWER_COLORS.put(22, new String[]{"#FFCC80", "#FFF3E0", "香槟玫瑰"});   // 香槟玫瑰
        FLOWER_COLORS.put(23, new String[]{"#9FA8DA", "#E8EAF6", "洋桔梗"});    // 洋桔梗
        FLOWER_COLORS.put(24, new String[]{"#F5F5F5", "#ECEFF1", "马蹄莲"});    // 马蹄莲
        FLOWER_COLORS.put(25, new String[]{"#EF5350", "#FFEBEE", "玫瑰花瓶"});   // 玫瑰花瓶
        FLOWER_COLORS.put(26, new String[]{"#FFF176", "#FFFDE7", "小雏菊桶花"}); // 小雏菊桶花
        FLOWER_COLORS.put(27, new String[]{"#8E24AA", "#F3E5F5", "紫玫瑰"});     // 紫玫瑰
        FLOWER_COLORS.put(28, new String[]{"#F5F5F5", "#ECEFF1", "白玫瑰"});     // 白玫瑰
        FLOWER_COLORS.put(29, new String[]{"#FF7043", "#FBE9E7", "多头玫瑰"});   // 多头玫瑰
        FLOWER_COLORS.put(30, new String[]{"#BDBDBD", "#FAFAFA", "情人草"});    // 情人草
        FLOWER_COLORS.put(31, new String[]{"#FF8A65", "#FBE9E7", "混搭花束"});   // 混搭花束
    }

    /**
     * 生成花卉SVG图片
     * @param id 花卉ID
     * @return SVG图片
     */
    @IgnoreAuth
    @RequestMapping("/{id}")
    public ResponseEntity<String> getFlowerSvg(@PathVariable Integer id) {
        String[] info = FLOWER_COLORS.getOrDefault(id, new String[]{"#E91E63", "#FCE4EC", "花卉"});
        String mainColor = info[0];
        String bgColor = info[1];
        String name = info[2];

        String svg = generateFlowerSvg(mainColor, bgColor, name, id);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.valueOf("image/svg+xml"));
        headers.setCacheControl("public, max-age=86400");
        return new ResponseEntity<>(svg, headers, HttpStatus.OK);
    }

    /**
     * 生成新闻/公告SVG图片
     */
    @IgnoreAuth
    @RequestMapping("/news/{id}")
    public ResponseEntity<String> getNewsSvg(@PathVariable Integer id) {
        String[] colors = {"#FF6B6B", "#4ECDC4", "#45B7D1", "#96CEB4", "#FFEAA7",
                           "#DDA0DD", "#98D8C8", "#F7DC6F", "#BB8FCE", "#85C1E9"};
        String color = colors[(id - 1) % colors.length];
        String[] titles = {"夏季特惠", "情人节", "配送升级", "母亲节", "获奖喜报",
                          "毕业季", "会员升级", "春季新品", "女神节", "圣诞跨年"};
        String title = (id - 1 < titles.length) ? titles[id - 1] : "公告";

        String svg = generateNewsSvg(color, title, id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.valueOf("image/svg+xml"));
        headers.setCacheControl("public, max-age=86400");
        return new ResponseEntity<>(svg, headers, HttpStatus.OK);
    }

    /**
     * 生成社区帖子SVG图片
     */
    @IgnoreAuth
    @RequestMapping("/post/{id}")
    public ResponseEntity<String> getPostSvg(@PathVariable Integer id) {
        String[] colors = {"#FF6B6B", "#4ECDC4", "#45B7D1", "#96CEB4", "#FFEAA7",
                           "#DDA0DD", "#98D8C8", "#F7DC6F", "#BB8FCE", "#85C1E9",
                           "#F8B500", "#6C5CE7"};
        String color = colors[(id - 1) % colors.length];

        String svg = generatePostSvg(color, id);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.valueOf("image/svg+xml"));
        headers.setCacheControl("public, max-age=86400");
        return new ResponseEntity<>(svg, headers, HttpStatus.OK);
    }

    private String generateFlowerSvg(String mainColor, String bgColor, String name, int id) {
        // 使用id生成不同的花瓣排列方式
        int petalCount = 5 + (id % 8); // 5-12片花瓣
        double angleStep = 360.0 / petalCount;
        double petalSize = 25 + (id % 15); // 花瓣大小各异

        StringBuilder petals = new StringBuilder();
        for (int i = 0; i < petalCount; i++) {
            double angle = Math.toRadians(i * angleStep - 90);
            double cx = 150 + 40 * Math.cos(angle);
            double cy = 140 + 40 * Math.sin(angle);
            // 花瓣略微变形
            double rx = petalSize * 0.65;
            double ry = petalSize * 0.45;
            double rotation = Math.toDegrees(angle);
            petals.append(String.format(
                "<ellipse cx=\"%.1f\" cy=\"%.1f\" rx=\"%.1f\" ry=\"%.1f\" transform=\"rotate(%.1f %.1f %.1f)\" fill=\"%s\" opacity=\"0.85\"/>",
                cx, cy, rx, ry, rotation, cx, cy, mainColor));
        }

        // 叶子
        String leafLeft = id % 3 == 0 ?
            "<ellipse cx=\"110\" cy=\"195\" rx=\"30\" ry=\"10\" transform=\"rotate(-30 110 195)\" fill=\"#4CAF50\" opacity=\"0.7\"/>" : "";
        String leafRight = id % 2 == 0 ?
            "<ellipse cx=\"190\" cy=\"195\" rx=\"30\" ry=\"10\" transform=\"rotate(30 190 195)\" fill=\"#4CAF50\" opacity=\"0.7\"/>" : "";

        return String.format(
            "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"300\" height=\"300\" viewBox=\"0 0 300 300\">\n" +
            "  <defs>\n" +
            "    <radialGradient id=\"bg%d\" cx=\"50%%\" cy=\"50%%\">\n" +
            "      <stop offset=\"0%%\" style=\"stop-color:%s;stop-opacity:0.3\"/>\n" +
            "      <stop offset=\"100%%\" style=\"stop-color:white;stop-opacity:1\"/>\n" +
            "    </radialGradient>\n" +
            "    <radialGradient id=\"center%d\" cx=\"50%%\" cy=\"50%%\">\n" +
            "      <stop offset=\"0%%\" style=\"stop-color:#FFD700;stop-opacity:1\"/>\n" +
            "      <stop offset=\"100%%\" style=\"stop-color:%s;stop-opacity:0.8\"/>\n" +
            "    </radialGradient>\n" +
            "  </defs>\n" +
            "  <rect width=\"300\" height=\"300\" fill=\"url(#bg%d)\" rx=\"12\"/>\n" +
            "  %s\n" +
            "  <circle cx=\"150\" cy=\"140\" r=\"20\" fill=\"url(#center%d)\"/>\n" +
            "  <rect x=\"147\" y=\"180\" width=\"6\" height=\"55\" fill=\"#4CAF50\" rx=\"3\"/>\n" +
            "  %s\n" +
            "  %s\n" +
            "  <line x1=\"147\" y1=\"210\" x2=\"130\" y2=\"225\" stroke=\"#4CAF50\" stroke-width=\"3\" rx=\"2\"/>\n" +
            "  <line x1=\"153\" y1=\"215\" x2=\"170\" y2=\"230\" stroke=\"#4CAF50\" stroke-width=\"3\" rx=\"2\"/>\n" +
            "  <text x=\"150\" y=\"275\" text-anchor=\"middle\" fill=\"%s\" font-size=\"14\" font-weight=\"bold\" font-family=\"sans-serif\">%s</text>\n" +
            "</svg>",
            id, bgColor, id, mainColor, id,
            petals.toString(), id,
            leafLeft, leafRight,
            mainColor, name
        );
    }

    private String generateNewsSvg(String color, String title, int id) {
        return String.format(
            "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"400\" height=\"250\" viewBox=\"0 0 400 250\">\n" +
            "  <defs>\n" +
            "    <linearGradient id=\"grad%d\" x1=\"0%%\" y1=\"0%%\" x2=\"100%%\" y2=\"100%%\">\n" +
            "      <stop offset=\"0%%\" style=\"stop-color:%s;stop-opacity:1\"/>\n" +
            "      <stop offset=\"100%%\" style=\"stop-color:%s;stop-opacity:0.6\"/>\n" +
            "    </linearGradient>\n" +
            "  </defs>\n" +
            "  <rect width=\"400\" height=\"250\" fill=\"url(#grad%d)\" rx=\"12\"/>\n" +
            "  <circle cx=\"320\" cy=\"60\" r=\"40\" fill=\"white\" opacity=\"0.15\"/>\n" +
            "  <circle cx=\"340\" cy=\"40\" r=\"25\" fill=\"white\" opacity=\"0.1\"/>\n" +
            "  <circle cx=\"60\" cy=\"200\" r=\"60\" fill=\"white\" opacity=\"0.1\"/>\n" +
            "  <circle cx=\"80\" cy=\"210\" r=\"40\" fill=\"white\" opacity=\"0.08\"/>\n" +
            "  <text x=\"200\" y=\"120\" text-anchor=\"middle\" fill=\"white\" font-size=\"28\" font-weight=\"bold\" font-family=\"sans-serif\">📢 %s</text>\n" +
            "  <text x=\"200\" y=\"155\" text-anchor=\"middle\" fill=\"white\" font-size=\"14\" font-family=\"sans-serif\" opacity=\"0.9\">花语阁 · 最新公告</text>\n" +
            "  <line x1=\"80\" y1=\"180\" x2=\"320\" y2=\"180\" stroke=\"white\" stroke-width=\"1\" opacity=\"0.3\"/>\n" +
            "</svg>",
            id, color, color, id, title
        );
    }

    private String generatePostSvg(String color, int id) {
        String[] titles = {"开箱分享", "用户体验", "经验分享", "晒单分享", "晒单分享",
                          "功能评测", "订阅体验", "养护分享", "家居分享", "技巧分享",
                          "话题讨论", "兴趣分享"};
        String title = (id - 1 < titles.length) ? titles[id - 1] : "社区帖子";

        return String.format(
            "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"400\" height=\"300\" viewBox=\"0 0 400 300\">\n" +
            "  <defs>\n" +
            "    <linearGradient id=\"pg%d\" x1=\"0%%\" y1=\"0%%\" x2=\"100%%\" y2=\"100%%\">\n" +
            "      <stop offset=\"0%%\" style=\"stop-color:%s;stop-opacity:1\"/>\n" +
            "      <stop offset=\"100%%\" style=\"stop-color:white;stop-opacity:1\"/>\n" +
            "    </linearGradient>\n" +
            "  </defs>\n" +
            "  <rect width=\"400\" height=\"300\" fill=\"url(#pg%d)\" rx=\"12\"/>\n" +
            "  <circle cx=\"200\" cy=\"120\" r=\"50\" fill=\"white\" opacity=\"0.3\"/>\n" +
            "  <text x=\"200\" y=\"130\" text-anchor=\"middle\" fill=\"%s\" font-size=\"48\" font-family=\"sans-serif\">🌸</text>\n" +
            "  <text x=\"200\" y=\"200\" text-anchor=\"middle\" fill=\"%s\" font-size=\"22\" font-weight=\"bold\" font-family=\"sans-serif\">%s</text>\n" +
            "  <text x=\"200\" y=\"230\" text-anchor=\"middle\" fill=\"%s\" font-size=\"13\" font-family=\"sans-serif\" opacity=\"0.7\">花语阁社区 · 花卉爱好者分享</text>\n" +
            "</svg>",
            id, color, id, color, color, title, color
        );
    }
}