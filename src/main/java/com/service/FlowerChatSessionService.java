package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerChatSessionEntity;
import com.utils.PageUtils;

import java.util.Map;

public interface FlowerChatSessionService extends IService<FlowerChatSessionEntity> {
    PageUtils queryPage(Map<String, Object> params);
}