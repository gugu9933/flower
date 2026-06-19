package com.config;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dao.FlowerKnowledgeDao;
import com.dao.NewsDao;
import com.dao.ShangpinxinxiDao;
import com.entity.FlowerKnowledgeEntity;
import com.entity.NewsEntity;
import com.entity.ShangpinxinxiEntity;

@Component
public class FlowerContentRepairInitializer implements CommandLineRunner {
    @Autowired
    private ShangpinxinxiDao shangpinxinxiDao;

    @Autowired
    private NewsDao newsDao;

    @Autowired
    private FlowerKnowledgeDao flowerKnowledgeDao;

    @Override
    public void run(String... args) {
        repairProducts();
        repairNews();
        repairKnowledge();
    }

    private void repairProducts() {
        Map<Long, ProductSeed> seeds = new LinkedHashMap<Long, ProductSeed>();
        seeds.put(1L, new ProductSeed("红玫瑰花束 11 朵", "玫瑰", 199F, 156,
            "热烈浪漫的经典款，适合表白、纪念日、求婚与生日祝福。醒花后斜剪根部，每天换水可延长花期。", "/wangshangchaoshi/upload/real/rose/rose-1.jpg"));
        seeds.put(2L, new ProductSeed("白百合花束", "百合", 168F, 132,
            "气质纯净，适合探望、婚礼、送长辈和正式场合。搭配浅色包装纸，整体更清爽。", "/wangshangchaoshi/upload/real/daisy/daisy-1.jpg"));
        seeds.put(3L, new ProductSeed("康乃馨花礼温馨款", "康乃馨", 128F, 145,
            "温柔耐看，适合母亲节、感谢老师和日常问候。浅水养护并勤修花脚即可。", "/wangshangchaoshi/upload/real/daisy/daisy-2.jpg"));
        seeds.put(4L, new ProductSeed("向日葵花束毕业季", "向日葵", 99F, 189,
            "象征阳光与前程，适合毕业、升学、鼓励和庆祝。搭配奶油色包装更上镜。", "/wangshangchaoshi/upload/real/sunflower/sunflower-1.jpg"));
        seeds.put(5L, new ProductSeed("郁金香花束节日款", "郁金香", 188F, 98,
            "线条简洁优雅，适合节日、纪念日和家居布置。不同颜色可表达不同情绪。", "/wangshangchaoshi/upload/real/tulip/tulip-1.jpg"));
        seeds.put(6L, new ProductSeed("满天星花束温柔陪伴", "满天星", 79F, 212,
            "轻盈自然，适合表白、道歉和日常小惊喜，也适合作为配花提升层次。", "/wangshangchaoshi/upload/real/dandelion/dandelion-1.jpg"));
        seeds.put(7L, new ProductSeed("白百合花礼婚礼款", "百合", 299F, 75,
            "适合婚礼、庆典和正式布置，画面干净高级，能快速提升整体仪式感。", "/wangshangchaoshi/upload/real/tulip/tulip-2.jpg"));
        seeds.put(8L, new ProductSeed("雏菊小花束治愈日常", "雏菊", 88F, 120,
            "清新治愈，适合办公桌、宿舍和轻松日常。预算友好，风格自然。", "/wangshangchaoshi/upload/real/daisy/daisy-3.jpg"));
        seeds.put(9L, new ProductSeed("香槟玫瑰礼盒款", "玫瑰", 238F, 109,
            "更适合高级纪念日和约会场景，温柔克制但不失仪式感。", "/wangshangchaoshi/upload/real/rose/rose-2.jpg"));
        seeds.put(10L, new ProductSeed("混搭花艺祝福款", "混搭花礼", 158F, 84,
            "适合生日、乔迁和祝贺场景，配色丰富，适应面广。", "/wangshangchaoshi/upload/real/sunflower/sunflower-2.jpg"));

        for (Map.Entry<Long, ProductSeed> entry : seeds.entrySet()) {
            ShangpinxinxiEntity entity = shangpinxinxiDao.selectById(entry.getKey());
            if (entity == null) {
                entity = new ShangpinxinxiEntity();
                entity.setId(entry.getKey());
                entity.setAddtime(new Date());
                applyProductSeed(entity, entry.getValue());
                shangpinxinxiDao.insert(entity);
            } else if (needsRepair(entity.getShangpinmingcheng()) || needsRepair(entity.getShangpinfenlei()) || needsRepair(entity.getShangpinxiangqing())) {
                applyProductSeed(entity, entry.getValue());
                shangpinxinxiDao.updateById(entity);
            }
        }
    }

    private void repairNews() {
        Map<Long, NewsSeed> seeds = new LinkedHashMap<Long, NewsSeed>();
        seeds.put(1L, new NewsSeed("618 鲜花专场开启", "平台上线精选花礼折扣专场，热门花束限时优惠。",
            "即日起平台开启 618 鲜花专场，玫瑰、向日葵、百合等热门商品均有不同程度优惠。欢迎前往鲜花商城查看详情。"));
        seeds.put(2L, new NewsSeed("毕业季送花指南发布", "毕业季送花搭配建议已经整理完毕。",
            "毕业季推荐向日葵、郁金香与浅色包装组合，时尚上镜也寓意积极。智能选花页面已同步更新毕业季推荐。"));
        seeds.put(3L, new NewsSeed("花卉社区发帖功能恢复", "社区帖子、评论、点赞链路已完成修复。",
            "目前花卉社区已支持正常发帖、评论和点赞，登录后即可参与互动。系统已清理不存在的帖子与错误历史内容。"));

        for (Map.Entry<Long, NewsSeed> entry : seeds.entrySet()) {
            NewsEntity entity = newsDao.selectById(entry.getKey());
            if (entity == null) {
                entity = new NewsEntity();
                entity.setId(entry.getKey());
                entity.setAddtime(new Date());
                applyNewsSeed(entity, entry.getValue());
                newsDao.insert(entity);
            } else if (needsRepair(entity.getTitle()) || needsRepair(entity.getIntroduction()) || needsRepair(entity.getContent())) {
                applyNewsSeed(entity, entry.getValue());
                newsDao.updateById(entity);
            }
        }
    }

    private void repairKnowledge() {
        Map<Long, KnowledgeSeed> seeds = new LinkedHashMap<Long, KnowledgeSeed>();
        seeds.put(1L, new KnowledgeSeed(1L, "红玫瑰", "玫瑰", "红色", "热烈真诚的爱", "表白、纪念日、求婚", "恋人、爱人", "醒花后斜剪根部，每日换水，避开暴晒与水果。", "象征热烈、坚定与浪漫。", "四季", "150-300 元", "红玫瑰是经典送礼花材，适合在强表达情绪的场合使用，搭配满天星会更柔和。"));
        seeds.put(2L, new KnowledgeSeed(4L, "向日葵", "向日葵", "黄色", "向阳而生，前程似锦", "毕业、升学、鼓励", "朋友、同学", "保持清洁水质，避免闷热环境，适当修剪花脚。", "象征希望、阳光与坚定。", "夏秋", "80-180 元", "向日葵适合拍照和庆祝场景，是毕业季最稳定的高人气选择之一。"));
        seeds.put(3L, new KnowledgeSeed(5L, "郁金香", "郁金香", "多色", "优雅、克制、浪漫", "纪念日、探望、家居布置", "恋人、朋友、自己", "水位不宜过高，避免暴晒，花苞微开时观赏期最佳。", "不同颜色表达不同情绪，整体气质简洁。", "春季", "120-260 元", "郁金香适合轻法式和简洁包装风格，比较适合追求氛围感的人群。"));
        seeds.put(4L, new KnowledgeSeed(8L, "雏菊", "雏菊", "白色", "清新、治愈、轻松", "办公、宿舍、日常", "朋友、自己", "远离空调直吹，保持通风，少量多次换水。", "适合轻松日常与小空间摆放。", "四季", "60-120 元", "雏菊预算友好，适合学生群体和小型桌面场景，是高性价比花材。"));

        for (Map.Entry<Long, KnowledgeSeed> entry : seeds.entrySet()) {
            FlowerKnowledgeEntity entity = flowerKnowledgeDao.selectById(entry.getKey());
            if (entity == null) {
                entity = new FlowerKnowledgeEntity();
                entity.setId(entry.getKey());
                entity.setAddtime(new Date());
                applyKnowledgeSeed(entity, entry.getValue());
                flowerKnowledgeDao.insert(entity);
            } else if (needsRepair(entity.getFlowerName()) || needsRepair(entity.getCategory()) || needsRepair(entity.getFlowerLanguage()) || needsRepair(entity.getKnowledgeText())) {
                applyKnowledgeSeed(entity, entry.getValue());
                flowerKnowledgeDao.updateById(entity);
            }
        }
    }

    private void applyProductSeed(ShangpinxinxiEntity entity, ProductSeed seed) {
        entity.setShangpinmingcheng(seed.name);
        entity.setShangpinfenlei(seed.category);
        entity.setPrice(seed.price);
        entity.setSavesColume(seed.sales);
        entity.setShangpinxiangqing(seed.description);
        entity.setTupian(seed.image);
    }

    private void applyNewsSeed(NewsEntity entity, NewsSeed seed) {
        entity.setTitle(seed.title);
        entity.setIntroduction(seed.introduction);
        entity.setContent(seed.content);
        entity.setPicture("/wangshangchaoshi/upload/real/rose/rose-1.jpg");
    }

    private void applyKnowledgeSeed(FlowerKnowledgeEntity entity, KnowledgeSeed seed) {
        entity.setFlowerId(seed.flowerId);
        entity.setFlowerName(seed.flowerName);
        entity.setCategory(seed.category);
        entity.setColor(seed.color);
        entity.setFlowerLanguage(seed.flowerLanguage);
        entity.setSuitableOccasion(seed.suitableOccasion);
        entity.setSuitablePerson(seed.suitablePerson);
        entity.setCareTips(seed.careTips);
        entity.setMeaning(seed.meaning);
        entity.setSeason(seed.season);
        entity.setPriceRange(seed.priceRange);
        entity.setKnowledgeText(seed.knowledgeText);
    }

    private boolean needsRepair(String value) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }
        return value.contains("??")
            || value.contains("锟")
            || value.contains("鑺")
            || value.contains("鍏")
            || value.contains("鐜")
            || value.contains("閮")
            || value.contains("闆")
            || value.contains("鍚")
            || value.contains("娣")
            || value.contains("婊")
            || value.contains("璇")
            || value.contains("€")
            || value.contains("楼");
    }

    private static class ProductSeed {
        private final String name;
        private final String category;
        private final Float price;
        private final Integer sales;
        private final String description;
        private final String image;

        private ProductSeed(String name, String category, Float price, Integer sales, String description, String image) {
            this.name = name;
            this.category = category;
            this.price = price;
            this.sales = sales;
            this.description = description;
            this.image = image;
        }
    }

    private static class NewsSeed {
        private final String title;
        private final String introduction;
        private final String content;

        private NewsSeed(String title, String introduction, String content) {
            this.title = title;
            this.introduction = introduction;
            this.content = content;
        }
    }

    private static class KnowledgeSeed {
        private final Long flowerId;
        private final String flowerName;
        private final String category;
        private final String color;
        private final String flowerLanguage;
        private final String suitableOccasion;
        private final String suitablePerson;
        private final String careTips;
        private final String meaning;
        private final String season;
        private final String priceRange;
        private final String knowledgeText;

        private KnowledgeSeed(Long flowerId, String flowerName, String category, String color, String flowerLanguage,
                              String suitableOccasion, String suitablePerson, String careTips, String meaning,
                              String season, String priceRange, String knowledgeText) {
            this.flowerId = flowerId;
            this.flowerName = flowerName;
            this.category = category;
            this.color = color;
            this.flowerLanguage = flowerLanguage;
            this.suitableOccasion = suitableOccasion;
            this.suitablePerson = suitablePerson;
            this.careTips = careTips;
            this.meaning = meaning;
            this.season = season;
            this.priceRange = priceRange;
            this.knowledgeText = knowledgeText;
        }
    }
}
