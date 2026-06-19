package com.controller;

import com.entity.FlowerImageGenEntity;
import com.service.FlowerImageGenService;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/flower_image_gen")
public class FlowerImageGenController {

    @Autowired
    private FlowerImageGenService flowerImageGenService;

    /**
     * 列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params) {
        PageUtils page = flowerImageGenService.queryPage(params);
        return R.ok().put("data", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        FlowerImageGenEntity flowerImageGen = flowerImageGenService.selectById(id);
        return R.ok().put("data", flowerImageGen);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FlowerImageGenEntity flowerImageGen) {
        flowerImageGenService.insert(flowerImageGen);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody FlowerImageGenEntity flowerImageGen) {
        flowerImageGenService.updateById(flowerImageGen);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        flowerImageGenService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}