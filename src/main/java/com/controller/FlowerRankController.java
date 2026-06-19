package com.controller;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.FlowerRankEntity;
import com.service.FlowerRankService;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/flower_rank")
public class FlowerRankController {

    @Autowired
    private FlowerRankService flowerRankService;

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params) {
        String type = (String) params.get("type");
        EntityWrapper<FlowerRankEntity> wrapper = new EntityWrapper<FlowerRankEntity>();
        if (type != null && !type.trim().isEmpty()) {
            wrapper.eq("rank_type", type.trim());
        }
        wrapper.orderBy("rank_position", true).orderBy("score", false);
        List<FlowerRankEntity> list = flowerRankService.selectList(wrapper);
        return R.ok().put("data", new PageUtils(list, (long) list.size(), 100, 1));
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params) {
        PageUtils page = flowerRankService.queryPage(params);
        return R.ok().put("data", page);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        FlowerRankEntity flowerRank = flowerRankService.selectById(id);
        return R.ok().put("data", flowerRank);
    }

    @RequestMapping("/save")
    public R save(@RequestBody FlowerRankEntity flowerRank) {
        flowerRankService.insert(flowerRank);
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody FlowerRankEntity flowerRank) {
        flowerRankService.updateById(flowerRank);
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        flowerRankService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/vote")
    public R vote(@RequestBody Map<String, Object> params) {
        Object idValue = params.get("id");
        if (idValue == null) {
            return R.error("排行榜记录不存在");
        }
        Long id = Long.valueOf(idValue.toString());
        FlowerRankEntity flowerRank = flowerRankService.selectById(id);
        if (flowerRank == null) {
            return R.error("排行榜记录不存在");
        }
        int voteCount = flowerRank.getVoteCount() == null ? 0 : flowerRank.getVoteCount();
        double score = flowerRank.getScore() == null ? 0D : flowerRank.getScore();
        flowerRank.setVoteCount(voteCount + 1);
        flowerRank.setScore(score + 0.1D);
        flowerRankService.updateById(flowerRank);
        return R.ok().put("data", flowerRank);
    }
}
