package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerRankEntity;
import com.utils.PageUtils;

import java.util.Map;

public interface FlowerRankService extends IService<FlowerRankEntity> {
    PageUtils queryPage(Map<String, Object> params);
}