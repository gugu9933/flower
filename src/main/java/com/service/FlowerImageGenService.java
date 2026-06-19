package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerImageGenEntity;
import com.utils.PageUtils;

import java.util.Map;

public interface FlowerImageGenService extends IService<FlowerImageGenEntity> {
    PageUtils queryPage(Map<String, Object> params);
}