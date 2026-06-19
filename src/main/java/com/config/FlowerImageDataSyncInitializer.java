package com.config;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.FlowerKnowledgeEntity;
import com.entity.FlowerPostEntity;
import com.entity.NewsEntity;
import com.entity.ShangpinxinxiEntity;
import com.service.FlowerKnowledgeService;
import com.service.NewsService;
import com.service.ShangpinxinxiService;
import com.service.FlowerPostService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
@Order(20)
public class FlowerImageDataSyncInitializer implements CommandLineRunner {
    @Autowired
    private ShangpinxinxiService shangpinxinxiService;

    @Autowired
    private FlowerKnowledgeService flowerKnowledgeService;

    @Autowired
    private NewsService newsService;

    @Autowired
    private FlowerPostService flowerPostService;

    @Override
    public void run(String... args) {
        syncProducts();
        syncKnowledge();
        syncNews();
        syncPosts();
    }

    private void syncProducts() {
        List<ShangpinxinxiEntity> products = shangpinxinxiService.selectList(new EntityWrapper<ShangpinxinxiEntity>());
        for (ShangpinxinxiEntity product : products) {
            String image = resolveImageByText(product.getShangpinmingcheng(), product.getShangpinfenlei(), product.getShangpinxiangqing());
            if (StringUtils.isNotBlank(image) && !image.equals(product.getTupian())) {
                product.setTupian(image);
                shangpinxinxiService.updateById(product);
            }
        }
    }

    private void syncKnowledge() {
        List<FlowerKnowledgeEntity> list = flowerKnowledgeService.selectList(new EntityWrapper<FlowerKnowledgeEntity>());
        for (FlowerKnowledgeEntity item : list) {
            String image = resolveImageByText(item.getFlowerName(), item.getCategory(), item.getMeaning(), item.getKnowledgeText());
            if (StringUtils.isBlank(item.getEmbeddingId()) || !item.getEmbeddingId().startsWith("img:")) {
                item.setEmbeddingId("img:" + image);
                flowerKnowledgeService.updateById(item);
            }
        }
    }

    private void syncNews() {
        List<NewsEntity> list = newsService.selectList(new EntityWrapper<NewsEntity>());
        for (NewsEntity item : list) {
            String image = resolveImageByText(item.getTitle(), item.getIntroduction(), item.getContent());
            if (StringUtils.isBlank(item.getPicture()) || !item.getPicture().contains("/upload/real/")) {
                item.setPicture(image);
                if (item.getAddtime() == null) {
                    item.setAddtime(new Date());
                }
                newsService.updateById(item);
            }
        }
    }

    private void syncPosts() {
        List<FlowerPostEntity> list = flowerPostService.selectList(new EntityWrapper<FlowerPostEntity>());
        for (FlowerPostEntity item : list) {
            String image = resolveImageByText(item.getTitle(), item.getCategory(), item.getContent());
            if (StringUtils.isBlank(item.getPicture()) || !item.getPicture().contains("/upload/real/")) {
                item.setPicture(image);
                flowerPostService.updateById(item);
            }
        }
    }

    private String resolveImageByText(String... values) {
        String text = String.join(" ", values == null ? new String[0] : values).toLowerCase();
        if (text.contains("向日葵") || text.contains("sunflower")) return FlowerImageLibrary.FORSYTHIA;
        if (text.contains("郁金香") || text.contains("tulip")) return FlowerImageLibrary.TULIP;
        if (text.contains("雏菊") || text.contains("daisy")) return FlowerImageLibrary.JASMINE;
        if (text.contains("蒲公英") || text.contains("dandelion")) return FlowerImageLibrary.PLUM;
        if (text.contains("康乃馨") || text.contains("母亲")) return FlowerImageLibrary.PEONY;
        if (text.contains("牡丹")) return FlowerImageLibrary.PEONY_HERB;
        if (text.contains("梅花")) return FlowerImageLibrary.PLUM;
        if (text.contains("桃花")) return FlowerImageLibrary.PEACH;
        if (text.contains("海棠")) return FlowerImageLibrary.BEGONIA;
        if (text.contains("玉兰")) return FlowerImageLibrary.MAGNOLIA;
        if (text.contains("茉莉")) return FlowerImageLibrary.JASMINE;
        if (text.contains("山茶")) return FlowerImageLibrary.CAMELLIA;
        if (text.contains("风信子")) return FlowerImageLibrary.HYACINTH;
        if (text.contains("百合")) return FlowerImageLibrary.WHITE_ORCHID;
        if (text.contains("栀子")) return FlowerImageLibrary.GARDENIA;
        if (text.contains("桂花")) return FlowerImageLibrary.OSMANTHUS;
        return FlowerImageLibrary.ROSE;
    }
}
