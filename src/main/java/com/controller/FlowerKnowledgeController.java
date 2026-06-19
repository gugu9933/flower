package com.controller;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.FlowerKnowledgeEntity;
import com.service.FlowerKnowledgeService;
import com.service.RagService;
import com.utils.PageUtils;
import com.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/flower_knowledge")
public class FlowerKnowledgeController {

    @Autowired
    private FlowerKnowledgeService knowledgeService;

    @Autowired
    private RagService ragService;

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params) {
        EntityWrapper<FlowerKnowledgeEntity> ew = new EntityWrapper<>();
        String category = (String) params.get("category");
        String keyword = (String) params.get("keyword");
        if (StringUtils.isNotBlank(category) && !"all".equals(category)) {
            ew.like("category", category);
        }
        if (StringUtils.isNotBlank(keyword)) {
            ew.andNew()
                .like("flower_name", keyword)
                .or()
                .like("category", keyword)
                .or()
                .like("flower_language", keyword)
                .or()
                .like("meaning", keyword)
                .or()
                .like("knowledge_text", keyword);
        }
        ew.orderBy("addtime", false);
        List<FlowerKnowledgeEntity> list = knowledgeService.selectList(ew);
        return R.ok().put("data", new PageUtils(list, (long) list.size(), 100, 1));
    }

    @IgnoreAuth
    @RequestMapping("/flower/{flowerId}")
    public R detailByFlowerId(@PathVariable("flowerId") Long flowerId) {
        EntityWrapper<FlowerKnowledgeEntity> ew = new EntityWrapper<>();
        ew.eq("flower_id", flowerId).last("limit 1");
        FlowerKnowledgeEntity knowledge = knowledgeService.selectOne(ew);
        return R.ok().put("data", knowledge);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params) {
        PageUtils page = knowledgeService.queryPage(params);
        return R.ok().put("data", page);
    }

    @RequestMapping("/save")
    public R save(@RequestBody FlowerKnowledgeEntity knowledge) {
        knowledgeService.insert(knowledge);
        ragService.refreshKnowledgeCache();
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody FlowerKnowledgeEntity knowledge) {
        knowledgeService.updateById(knowledge);
        ragService.refreshKnowledgeCache();
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        knowledgeService.deleteBatchIds(Arrays.asList(ids));
        ragService.refreshKnowledgeCache();
        return R.ok();
    }

    @RequestMapping("/reindex")
    public R reindex() {
        ragService.refreshKnowledgeCache();
        return R.ok("知识库向量重建完成");
    }
}
