package com.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.FlowerCommentDao;
import com.dao.FlowerPostDao;
import com.entity.FlowerCommentEntity;
import com.entity.FlowerPostEntity;
import com.service.FlowerCommentService;
import com.service.TokenService;
import com.utils.AuthHelper;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;

@RestController
@RequestMapping("/flower_comment")
public class FlowerCommentController {
    @Autowired
    private FlowerCommentDao flowerCommentDao;

    @Autowired
    private FlowerCommentService flowerCommentService;

    @Autowired
    private FlowerPostDao flowerPostDao;

    @Autowired
    private TokenService tokenService;

    private Long getUserIdFromSessionOrToken(HttpServletRequest request) {
        return AuthHelper.resolveUserId(request, tokenService);
    }

    private void refreshPostCommentCount(Long postId) {
        if (postId == null) {
            return;
        }
        int count = flowerCommentDao.selectCount(new EntityWrapper<FlowerCommentEntity>().eq("post_id", postId));
        FlowerPostEntity post = flowerPostDao.selectById(postId);
        if (post != null) {
            post.setCommentCount(count);
            flowerPostDao.updateById(post);
        }
    }

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, FlowerCommentEntity flowerComment) {
        EntityWrapper<FlowerCommentEntity> ew = new EntityWrapper<FlowerCommentEntity>();
        if (flowerComment.getPostId() != null) {
            ew.eq("post_id", flowerComment.getPostId());
        }
        ew.orderBy("addtime", false);
        PageUtils page = flowerCommentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, flowerComment), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, FlowerCommentEntity flowerComment) {
        EntityWrapper<FlowerCommentEntity> ew = new EntityWrapper<FlowerCommentEntity>();
        if (flowerComment.getPostId() != null) {
            ew.eq("post_id", flowerComment.getPostId());
        }
        ew.orderBy("addtime", false);
        PageUtils page = flowerCommentService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, flowerComment), params), params));
        return R.ok().put("data", page);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        return R.ok().put("data", flowerCommentDao.selectById(id));
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        return R.ok().put("data", flowerCommentDao.selectById(id));
    }

    @RequestMapping("/add")
    public R add(@RequestBody FlowerCommentEntity flowerComment, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        if (flowerComment.getPostId() == null) {
            return R.error("帖子不存在");
        }
        FlowerPostEntity post = flowerPostDao.selectById(flowerComment.getPostId());
        if (post == null) {
            return R.error("帖子不存在");
        }
        if (StringUtils.isBlank(flowerComment.getContent())) {
            return R.error("评论内容不能为空");
        }
        flowerComment.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        flowerComment.setUserid(userId);
        flowerComment.setAddtime(new Date());
        if (StringUtils.isBlank(flowerComment.getUsername())) {
            flowerComment.setUsername((String) request.getSession().getAttribute("username"));
        }
        if (StringUtils.isBlank(flowerComment.getUsername())) {
            flowerComment.setUsername("用户" + userId);
        }
        flowerCommentDao.insert(flowerComment);
        refreshPostCommentCount(flowerComment.getPostId());
        return R.ok().put("data", flowerComment);
    }

    @RequestMapping("/save")
    public R save(@RequestBody FlowerCommentEntity flowerComment) {
        if (flowerComment.getId() == null) {
            flowerComment.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        }
        if (flowerComment.getAddtime() == null) {
            flowerComment.setAddtime(new Date());
        }
        flowerCommentDao.insert(flowerComment);
        refreshPostCommentCount(flowerComment.getPostId());
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody FlowerCommentEntity flowerComment) {
        flowerCommentDao.updateById(flowerComment);
        refreshPostCommentCount(flowerComment.getPostId());
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        Set<Long> postIds = new HashSet<Long>();
        for (Long id : ids) {
            FlowerCommentEntity comment = flowerCommentDao.selectById(id);
            if (comment != null && comment.getPostId() != null) {
                postIds.add(comment.getPostId());
            }
        }
        flowerCommentDao.deleteBatchIds(Arrays.asList(ids));
        for (Long postId : postIds) {
            refreshPostCommentCount(postId);
        }
        return R.ok();
    }
}
