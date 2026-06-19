package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.FlowerCommentEntity;
import com.utils.PageUtils;
import com.dao.FlowerPostDao;
import java.util.Map;

public interface FlowerCommentService extends IService<FlowerCommentEntity> {
    PageUtils queryPage(Map<String, Object> params);
    PageUtils queryPage(Map<String, Object> params, Wrapper<FlowerCommentEntity> wrapper);
    FlowerPostDao getPostDao();
}