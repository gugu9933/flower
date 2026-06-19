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
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.dao.FlowerCommentDao;
import com.dao.FlowerPostDao;
import com.entity.FlowerCommentEntity;
import com.entity.FlowerPostEntity;
import com.service.FlowerPostService;
import com.service.TokenService;
import com.utils.AuthHelper;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;

@RestController
@RequestMapping("/flower_post")
public class FlowerPostController {
    private static final String STATUS_PENDING_REVIEW = "待审核";
    private static final String STATUS_PUBLISHED = "已发布";
    private static final String STATUS_REJECTED = "已驳回";

    @Autowired
    private FlowerPostDao flowerPostDao;

    @Autowired
    private FlowerPostService flowerPostService;

    @Autowired
    private FlowerCommentDao flowerCommentDao;

    @Autowired
    private TokenService tokenService;

    private Long getUserIdFromSessionOrToken(HttpServletRequest request) {
        return AuthHelper.resolveUserId(request, tokenService);
    }

    private void refreshCommentCount(FlowerPostEntity post) {
        if (post == null || post.getId() == null) {
            return;
        }
        int count = flowerCommentDao.selectCount(new EntityWrapper<FlowerCommentEntity>().eq("post_id", post.getId()));
        post.setCommentCount(count);
    }

    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, FlowerPostEntity flowerPost) {
        EntityWrapper<FlowerPostEntity> ew = new EntityWrapper<FlowerPostEntity>();
        if (StringUtils.isNotBlank(flowerPost.getCategory())) {
            ew.eq("category", flowerPost.getCategory());
        }
        if (StringUtils.isNotBlank(flowerPost.getTitle())) {
            ew.like("title", flowerPost.getTitle().replace("%", ""));
        }
        ew.eq("status", STATUS_PUBLISHED);
        ew.orderBy("addtime", false);
        PageUtils page = flowerPostService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, flowerPost), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, FlowerPostEntity flowerPost) {
        Wrapper<FlowerPostEntity> ew = new EntityWrapper<FlowerPostEntity>();
        if (StringUtils.isNotBlank(flowerPost.getTitle())) {
            ew.like("title", flowerPost.getTitle().replace("%", ""));
        }
        PageUtils page = flowerPostService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, flowerPost), params), params));
        return R.ok().put("data", page);
    }

    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        FlowerPostEntity post = flowerPostDao.selectById(id);
        if (post != null) {
            post.setViewCount((post.getViewCount() == null ? 0 : post.getViewCount()) + 1);
            refreshCommentCount(post);
            flowerPostDao.updateById(post);
        }
        return R.ok().put("data", post);
    }

    @IgnoreAuth
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        FlowerPostEntity post = flowerPostDao.selectById(id);
        if (post == null) {
            return R.error(404, "帖子不存在");
        }
        refreshCommentCount(post);
        return R.ok().put("data", post);
    }

    @RequestMapping("/add")
    public R add(@RequestBody FlowerPostEntity flowerPost, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        if (StringUtils.isBlank(flowerPost.getTitle()) || StringUtils.isBlank(flowerPost.getContent())) {
            return R.error("标题和内容不能为空");
        }
        flowerPost.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        flowerPost.setUserid(userId);
        flowerPost.setAddtime(new Date());
        flowerPost.setStatus(STATUS_PUBLISHED);
        flowerPost.setViewCount(0);
        flowerPost.setLikeCount(0);
        flowerPost.setCommentCount(0);
        if (StringUtils.isBlank(flowerPost.getUsername())) {
            flowerPost.setUsername((String) request.getSession().getAttribute("username"));
        }
        if (StringUtils.isBlank(flowerPost.getUsername())) {
            flowerPost.setUsername("用户" + userId);
        }
        flowerPostDao.insert(flowerPost);
        return R.ok("发帖成功").put("data", flowerPost);
    }

    @RequestMapping("/save")
    public R save(@RequestBody FlowerPostEntity flowerPost) {
        if (flowerPost.getId() == null) {
            flowerPost.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        }
        if (flowerPost.getAddtime() == null) {
            flowerPost.setAddtime(new Date());
        }
        if (flowerPost.getStatus() == null) {
            flowerPost.setStatus(STATUS_PUBLISHED);
        }
        if (flowerPost.getViewCount() == null) {
            flowerPost.setViewCount(0);
        }
        if (flowerPost.getLikeCount() == null) {
            flowerPost.setLikeCount(0);
        }
        if (flowerPost.getCommentCount() == null) {
            flowerPost.setCommentCount(0);
        }
        flowerPostDao.insert(flowerPost);
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody FlowerPostEntity flowerPost) {
        if (flowerPost.getStatus() == null) {
            FlowerPostEntity current = flowerPostDao.selectById(flowerPost.getId());
            if (current != null) {
                flowerPost.setStatus(current.getStatus());
            }
        }
        flowerPostDao.updateById(flowerPost);
        return R.ok();
    }

    @RequestMapping("/review/{id}")
    public R review(@PathVariable("id") Long id, @RequestBody Map<String, Object> params) {
        FlowerPostEntity post = flowerPostDao.selectById(id);
        if (post == null) {
            return R.error("帖子不存在");
        }
        String action = params.get("action") == null ? "" : params.get("action").toString();
        if ("approve".equalsIgnoreCase(action)) {
            post.setStatus(STATUS_PUBLISHED);
        } else if ("reject".equalsIgnoreCase(action)) {
            post.setStatus(STATUS_REJECTED);
        } else {
            return R.error("审核动作不正确");
        }
        flowerPostDao.updateById(post);
        return R.ok().put("data", post);
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids, HttpServletRequest request) {
        flowerPostDao.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/like/{id}")
    public R like(@PathVariable("id") Long id, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        FlowerPostEntity post = flowerPostDao.selectById(id);
        if (post == null) {
            return R.error("帖子不存在");
        }
        String sessionKey = "flowerPostLike:" + id;
        @SuppressWarnings("unchecked")
        Set<Long> likedUsers = (Set<Long>) request.getSession().getAttribute(sessionKey);
        if (likedUsers == null) {
            likedUsers = new HashSet<Long>();
        }
        if (likedUsers.contains(userId)) {
            refreshCommentCount(post);
            return R.ok("你已经点过赞了").put("data", post);
        }
        likedUsers.add(userId);
        request.getSession().setAttribute(sessionKey, likedUsers);
        post.setLikeCount((post.getLikeCount() == null ? 0 : post.getLikeCount()) + 1);
        refreshCommentCount(post);
        flowerPostDao.updateById(post);
        return R.ok().put("data", post);
    }
}
