package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;

@TableName("flower_knowledge")
public class FlowerKnowledgeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long flowerId;

    private String flowerName;

    private String category;

    private String color;

    private String flowerLanguage;

    private String suitableOccasion;

    private String suitablePerson;

    private String careTips;

    private String meaning;

    private String season;

    private String priceRange;

    private String knowledgeText;

    private String embeddingId;

    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFlowerId() { return flowerId; }
    public void setFlowerId(Long flowerId) { this.flowerId = flowerId; }

    public String getFlowerName() { return flowerName; }
    public void setFlowerName(String flowerName) { this.flowerName = flowerName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getFlowerLanguage() { return flowerLanguage; }
    public void setFlowerLanguage(String flowerLanguage) { this.flowerLanguage = flowerLanguage; }

    public String getSuitableOccasion() { return suitableOccasion; }
    public void setSuitableOccasion(String suitableOccasion) { this.suitableOccasion = suitableOccasion; }

    public String getSuitablePerson() { return suitablePerson; }
    public void setSuitablePerson(String suitablePerson) { this.suitablePerson = suitablePerson; }

    public String getCareTips() { return careTips; }
    public void setCareTips(String careTips) { this.careTips = careTips; }

    public String getMeaning() { return meaning; }
    public void setMeaning(String meaning) { this.meaning = meaning; }

    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }

    public String getPriceRange() { return priceRange; }
    public void setPriceRange(String priceRange) { this.priceRange = priceRange; }

    public String getKnowledgeText() { return knowledgeText; }
    public void setKnowledgeText(String knowledgeText) { this.knowledgeText = knowledgeText; }

    public String getEmbeddingId() { return embeddingId; }
    public void setEmbeddingId(String embeddingId) { this.embeddingId = embeddingId; }

    public Date getAddtime() { return addtime; }
    public void setAddtime(Date addtime) { this.addtime = addtime; }
}