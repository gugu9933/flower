package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerChatMessageEntity;
import com.utils.PageUtils;

import java.util.Map;

public interface FlowerChatMessageService extends IService<FlowerChatMessageEntity> {
    PageUtils queryPage(Map<String, Object> params);
}