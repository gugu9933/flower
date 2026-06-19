package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FlowerImageGenDao;
import com.entity.FlowerImageGenEntity;
import com.service.FlowerImageGenService;

@Service("flowerImageGenService")
public class FlowerImageGenServiceImpl extends ServiceImpl<FlowerImageGenDao, FlowerImageGenEntity> implements FlowerImageGenService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerImageGenEntity> page = this.selectPage(
                new Query<FlowerImageGenEntity>(params).getPage(),
                new EntityWrapper<FlowerImageGenEntity>()
        );
        return new PageUtils(page);
    }
}