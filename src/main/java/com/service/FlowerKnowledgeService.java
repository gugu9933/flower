package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerKnowledgeEntity;
import com.utils.PageUtils;

import java.util.Map;

public interface FlowerKnowledgeService extends IService<FlowerKnowledgeEntity> {
    PageUtils queryPage(Map<String, Object> params);
}