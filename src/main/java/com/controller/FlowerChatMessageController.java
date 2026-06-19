package com.controller;

import com.entity.FlowerChatMessageEntity;
import com.service.FlowerChatMessageService;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/flower_chat_message")
public class FlowerChatMessageController {

    @Autowired
    private FlowerChatMessageService flowerChatMessageService;

    /**
     * 分页列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params) {
        PageUtils page = flowerChatMessageService.queryPage(params);
        return R.ok().put("data", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        FlowerChatMessageEntity entity = flowerChatMessageService.selectById(id);
        return R.ok().put("data", entity);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FlowerChatMessageEntity entity) {
        flowerChatMessageService.insert(entity);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody FlowerChatMessageEntity entity) {
        flowerChatMessageService.updateById(entity);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        flowerChatMessageService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}