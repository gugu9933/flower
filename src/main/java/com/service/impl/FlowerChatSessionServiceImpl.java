package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FlowerChatSessionDao;
import com.entity.FlowerChatSessionEntity;
import com.service.FlowerChatSessionService;

@Service("flowerChatSessionService")
public class FlowerChatSessionServiceImpl extends ServiceImpl<FlowerChatSessionDao, FlowerChatSessionEntity> implements FlowerChatSessionService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerChatSessionEntity> page = this.selectPage(
                new Query<FlowerChatSessionEntity>(params).getPage(),
                new EntityWrapper<FlowerChatSessionEntity>()
        );
        return new PageUtils(page);
    }
}