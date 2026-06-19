package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;

import com.dao.FlowerKnowledgeDao;
import com.entity.FlowerKnowledgeEntity;
import com.service.FlowerKnowledgeService;

@Service("flowerKnowledgeService")
public class FlowerKnowledgeServiceImpl extends ServiceImpl<FlowerKnowledgeDao, FlowerKnowledgeEntity> implements FlowerKnowledgeService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FlowerKnowledgeEntity> page = this.selectPage(
                new Query<FlowerKnowledgeEntity>(params).getPage(),
                new EntityWrapper<FlowerKnowledgeEntity>()
        );
        return new PageUtils(page);
    }
}