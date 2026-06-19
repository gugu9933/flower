package com.controller;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.FlowerChatMessageDao;
import com.entity.FlowerChatMessageEntity;
import com.entity.FlowerChatSessionEntity;
import com.service.FlowerChatSessionService;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/flower_chat_session")
public class FlowerChatSessionController {

    @Autowired
    private FlowerChatSessionService flowerChatSessionService;

    @Autowired
    private FlowerChatMessageDao flowerChatMessageDao;

    /**
     * 列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params) {
        PageUtils page = flowerChatSessionService.queryPage(params);
        return R.ok().put("data", page);
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        FlowerChatSessionEntity session = flowerChatSessionService.selectById(id);
        if (session != null) {
            List<FlowerChatMessageEntity> messages = flowerChatMessageDao.selectList(
                    new EntityWrapper<FlowerChatMessageEntity>().eq("session_id", id)
            );
            return R.ok().put("data", session).put("messages", messages);
        }
        return R.error("会话不存在");
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        for (Long id : ids) {
            flowerChatMessageDao.delete(new EntityWrapper<FlowerChatMessageEntity>().eq("session_id", id));
        }
        flowerChatSessionService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}