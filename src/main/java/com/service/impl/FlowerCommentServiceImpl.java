package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.FlowerCommentDao;
import com.dao.FlowerPostDao;
import com.entity.FlowerCommentEntity;
import com.service.FlowerCommentService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service("flowerCommentService")
public class FlowerCommentServiceImpl extends ServiceImpl<FlowerCommentDao, FlowerCommentEntity> implements FlowerCommentService {
    @Autowired
    private FlowerPostDao flowerPostDao;
    
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerCommentEntity> page = this.selectPage(
            new Query<FlowerCommentEntity>(params).getPage(),
            new EntityWrapper<FlowerCommentEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<FlowerCommentEntity> wrapper) {
        Page<FlowerCommentEntity> page = this.selectPage(
            new Query<FlowerCommentEntity>(params).getPage(),
            wrapper
        );
        return new PageUtils(page);
    }
    
    @Override
    public FlowerPostDao getPostDao() {
        return flowerPostDao;
    }
}