package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FlowerChatMessageDao;
import com.entity.FlowerChatMessageEntity;
import com.service.FlowerChatMessageService;

@Service("flowerChatMessageService")
public class FlowerChatMessageServiceImpl extends ServiceImpl<FlowerChatMessageDao, FlowerChatMessageEntity> implements FlowerChatMessageService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerChatMessageEntity> page = this.selectPage(
                new Query<FlowerChatMessageEntity>(params).getPage(),
                new EntityWrapper<FlowerChatMessageEntity>()
        );
        return new PageUtils(page);
    }
}