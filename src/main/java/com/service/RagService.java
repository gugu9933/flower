package com.service;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.FlowerKnowledgeDao;
import com.entity.FlowerKnowledgeEntity;
import com.entity.ShangpinxinxiEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RagService {

    private static final Logger log = LoggerFactory.getLogger(RagService.class);

    @Autowired
    private FlowerKnowledgeDao flowerKnowledgeDao;

    @Autowired
    private EmbeddingService embeddingService;

    @Autowired
    private ShangpinxinxiService shangpinxinxiService;

    // 知识库缓存
    private List<KnowledgeVector> knowledgeCache = new ArrayList<>();

    @PostConstruct
    public void init() {
        refreshKnowledgeCache();
    }

    /**
     * 刷新知识库缓存
     */
    public void refreshKnowledgeCache() {
        try {
            List<FlowerKnowledgeEntity> allKnowledge = flowerKnowledgeDao.selectList(null);
            knowledgeCache.clear();
            for (FlowerKnowledgeEntity k : allKnowledge) {
                float[] vector = embeddingService.embed(k.getKnowledgeText());
                knowledgeCache.add(new KnowledgeVector(k, vector));
            }
            log.info("知识库加载完成，共 {} 条", knowledgeCache.size());
        } catch (Exception e) {
            log.error("知识库加载失败: {}", e.getMessage());
        }
    }

    /**
     * RAG检索：返回最相关的Top-K条知识
     */
    public String retrieveContext(String query) {
        return retrieveContext(query, 5);
    }

    public String retrieveContext(String query, int topK) {
        if (knowledgeCache.isEmpty()) {
            return "";
        }

        // 1. 查询向量化
        float[] queryVector = embeddingService.embed(query);

        // 2. 计算相似度并排序
        List<SearchResult> results = new ArrayList<>();
        for (KnowledgeVector kv : knowledgeCache) {
            double score = embeddingService.cosineSimilarity(queryVector, kv.vector);
            results.add(new SearchResult(kv.entity, score));
        }

        results.sort(Comparator.comparingDouble((SearchResult a) -> a.score).reversed());
        List<SearchResult> topResults = results.subList(0, Math.min(topK, results.size()));

        // 3. 业务排序：提升有库存的商品
        rerankByBusiness(topResults);

        // 4. 构建上下文
        StringBuilder context = new StringBuilder();
        for (SearchResult r : topResults) {
            if (r.score < 0.3) continue;
            FlowerKnowledgeEntity k = r.entity;
            context.append(String.format(
                "【%s】花语：%s | 适用场合：%s | 适用对象：%s | 养护：%s\n",
                k.getFlowerName() != null ? k.getFlowerName() : "",
                k.getFlowerLanguage() != null ? k.getFlowerLanguage() : "",
                k.getSuitableOccasion() != null ? k.getSuitableOccasion() : "",
                k.getSuitablePerson() != null ? k.getSuitablePerson() : "",
                k.getCareTips() != null ? k.getCareTips() : ""
            ));
        }

        // 5. 补充商品信息
        appendProductInfo(context, query);

        return context.toString();
    }

    private void rerankByBusiness(List<SearchResult> results) {
        for (SearchResult r : results) {
            Long flowerId = r.entity.getFlowerId();
            if (flowerId != null) {
                try {
                    ShangpinxinxiEntity product = shangpinxinxiService.selectById(flowerId);
                    if (product != null && product.getPrice() != null) {
                        r.score += 0.1;
                    }
                } catch (Exception ignored) {}
            }
        }
        results.sort(Comparator.comparingDouble((SearchResult a) -> a.score).reversed());
    }

    private void appendProductInfo(StringBuilder context, String query) {
        try {
            List<ShangpinxinxiEntity> products = shangpinxinxiService.selectList(new EntityWrapper<>());
            for (ShangpinxinxiEntity p : products) {
                String name = p.getShangpinmingcheng();
                String fenlei = p.getShangpinfenlei();
                if ((name != null && query.contains(name))
                    || (fenlei != null && query.contains(fenlei))) {
                    context.append(String.format(
                        "【当前在售】%s | ¥%.2f | 分类：%s\n",
                        name, p.getPrice(), fenlei
                    ));
                }
            }
        } catch (Exception ignored) {}
    }

    private static class KnowledgeVector {
        FlowerKnowledgeEntity entity;
        float[] vector;
        KnowledgeVector(FlowerKnowledgeEntity e, float[] v) { this.entity = e; this.vector = v; }
    }

    private static class SearchResult {
        FlowerKnowledgeEntity entity;
        double score;
        SearchResult(FlowerKnowledgeEntity e, double s) { this.entity = e; this.score = s; }
    }
}