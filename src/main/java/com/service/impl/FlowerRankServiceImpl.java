package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FlowerRankDao;
import com.entity.FlowerRankEntity;
import com.service.FlowerRankService;

@Service("flowerRankService")
public class FlowerRankServiceImpl extends ServiceImpl<FlowerRankDao, FlowerRankEntity> implements FlowerRankService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerRankEntity> page = this.selectPage(
                new Query<FlowerRankEntity>(params).getPage(),
                new EntityWrapper<FlowerRankEntity>()
        );
        return new PageUtils(page);
    }
}