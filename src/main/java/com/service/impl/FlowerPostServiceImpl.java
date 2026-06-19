package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.FlowerPostDao;
import com.entity.FlowerPostEntity;
import com.service.FlowerPostService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service("flowerPostService")
public class FlowerPostServiceImpl extends ServiceImpl<FlowerPostDao, FlowerPostEntity> implements FlowerPostService {
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerPostEntity> page = this.selectPage(
            new Query<FlowerPostEntity>(params).getPage(),
            new EntityWrapper<FlowerPostEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<FlowerPostEntity> wrapper) {
        Page<FlowerPostEntity> page = this.selectPage(
            new Query<FlowerPostEntity>(params).getPage(),
            wrapper
        );
        return new PageUtils(page);
    }
}