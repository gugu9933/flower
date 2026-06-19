package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerPostEntity;
import com.utils.PageUtils;
import java.util.Map;

public interface FlowerPostService extends IService<FlowerPostEntity> {
    PageUtils queryPage(Map<String, Object> params);
    PageUtils queryPage(Map<String, Object> params, Wrapper<FlowerPostEntity> wrapper);
}