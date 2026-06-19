package com.controller;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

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
import com.entity.TokenEntity;
import com.entity.YonghuEntity;
import com.entity.view.YonghuView;
import com.service.TokenService;
import com.service.YonghuService;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;

/**
 * 用户
 */
@RestController
@RequestMapping("/yonghu")
public class YonghuController {
    private static final String ROLE_USER = "用户";

    @Autowired
    private YonghuService yonghuService;

    @Autowired
    private TokenService tokenService;

    @IgnoreAuth
    @RequestMapping(value = "/login")
    public R login(String username, String lianxidianhua, String password, String captcha, HttpServletRequest request) {
        String account = StringUtils.trimToEmpty(lianxidianhua);
        if (StringUtils.isBlank(account)) {
            account = StringUtils.trimToEmpty(username);
        }
        if (StringUtils.isBlank(account) || StringUtils.isBlank(password)) {
            return R.error("用户名或密码不能为空");
        }

        YonghuEntity user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("lianxidianhua", account));
        if (user == null) {
            user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuming", account));
        }
        if (user == null) {
            return R.error("账号或密码不正确");
        }
        String inputMd5 = MD5Util.md5(password);
        if (!inputMd5.equals(user.getMima()) && !password.equals(user.getMima())) {
            return R.error("账号或密码不正确");
        }

        request.getSession().setAttribute("userId", user.getId());
        request.getSession().setAttribute("role", ROLE_USER);
        request.getSession().setAttribute("tableName", "yonghu");
        request.getSession().setAttribute("username", StringUtils.defaultIfBlank(user.getYonghuming(), user.getLianxidianhua()));

        String token = tokenService.generateToken(user.getId(), StringUtils.defaultIfBlank(user.getYonghuming(), account), "yonghu", ROLE_USER);
        return R.ok().put("token", token).put("userId", user.getId()).put("data", user);
    }

    @IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody YonghuEntity yonghu) {
        YonghuEntity user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuming", yonghu.getYonghuming()));
        if (user != null) {
            return R.error("注册用户已存在");
        }
        Long uId = new Date().getTime();
        yonghu.setId(uId);
        if (yonghu.getMima() != null) {
            yonghu.setMima(MD5Util.md5(yonghu.getMima()));
        }
        yonghuService.insert(yonghu);
        return R.ok();
    }

    @RequestMapping("/logout")
    public R logout(HttpServletRequest request) {
        request.getSession().invalidate();
        return R.ok("退出成功");
    }

    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request) {
        Long id = (Long) request.getSession().getAttribute("userId");
        if (id == null) {
            String token = request.getHeader("Token");
            if (StringUtils.isBlank(token)) {
                token = request.getHeader("token");
            }
            if (StringUtils.isBlank(token)) {
                String authorization = request.getHeader("Authorization");
                if (StringUtils.isBlank(authorization)) {
                    authorization = request.getHeader("authorization");
                }
                if (StringUtils.isNotBlank(authorization)) {
                    token = authorization.toLowerCase().startsWith("bearer ") ? authorization.substring(7).trim() : authorization.trim();
                }
            }
            if (StringUtils.isNotBlank(token)) {
                TokenEntity tokenEntity = tokenService.getTokenEntity(token);
                if (tokenEntity != null) {
                    id = tokenEntity.getUserid();
                    request.getSession().setAttribute("userId", tokenEntity.getUserid());
                    request.getSession().setAttribute("role", tokenEntity.getRole());
                    request.getSession().setAttribute("tableName", tokenEntity.getTablename());
                    request.getSession().setAttribute("username", tokenEntity.getUsername());
                }
            }
        }
        if (id == null) {
            return R.error(401, "请先登录");
        }
        YonghuEntity user = yonghuService.selectById(id);
        if (user == null) {
            return R.error(404, "用户不存在");
        }
        return R.ok().put("data", user);
    }

    @IgnoreAuth
    @RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request) {
        YonghuEntity user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuming", username));
        if (user == null) {
            return R.error("账号不存在");
        }
        user.setMima(MD5Util.md5("123456"));
        yonghuService.updateById(user);
        return R.ok("密码已重置为：123456");
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, YonghuEntity yonghu, HttpServletRequest request) {
        EntityWrapper<YonghuEntity> ew = new EntityWrapper<YonghuEntity>();
        PageUtils page = yonghuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghu), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, YonghuEntity yonghu, HttpServletRequest request) {
        EntityWrapper<YonghuEntity> ew = new EntityWrapper<YonghuEntity>();
        PageUtils page = yonghuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghu), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R lists(YonghuEntity yonghu) {
        EntityWrapper<YonghuEntity> ew = new EntityWrapper<YonghuEntity>();
        ew.allEq(MPUtil.allEQMapPre(yonghu, "yonghu"));
        return R.ok().put("data", yonghuService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(YonghuEntity yonghu) {
        EntityWrapper<YonghuEntity> ew = new EntityWrapper<YonghuEntity>();
        ew.allEq(MPUtil.allEQMapPre(yonghu, "yonghu"));
        YonghuView yonghuView = yonghuService.selectView(ew);
        return R.ok("查询用户成功").put("data", yonghuView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        YonghuEntity yonghu = yonghuService.selectById(id);
        return R.ok().put("data", yonghu);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        YonghuEntity yonghu = yonghuService.selectById(id);
        return R.ok().put("data", yonghu);
    }

    @RequestMapping("/save")
    public R save(@RequestBody YonghuEntity yonghu, HttpServletRequest request) {
        yonghu.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        YonghuEntity user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuming", yonghu.getYonghuming()));
        if (user != null) {
            return R.error("用户已存在");
        }
        yonghuService.insert(yonghu);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody YonghuEntity yonghu, HttpServletRequest request) {
        yonghu.setId(new Date().getTime() + Double.valueOf(Math.floor(Math.random() * 1000)).longValue());
        YonghuEntity user = yonghuService.selectOne(new EntityWrapper<YonghuEntity>().eq("yonghuming", yonghu.getYonghuming()));
        if (user != null) {
            return R.error("用户已存在");
        }
        yonghuService.insert(yonghu);
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody YonghuEntity yonghu, HttpServletRequest request) {
        yonghuService.updateById(yonghu);
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        yonghuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/remind/{columnName}/{type}")
    public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request,
                         @PathVariable("type") String type, @RequestParam Map<String, Object> map) {
        map.put("column", columnName);
        map.put("type", type);

        if (type.equals("2")) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Calendar c = Calendar.getInstance();
            if (map.get("remindstart") != null) {
                Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, remindStart);
                map.put("remindstart", sdf.format(c.getTime()));
            }
            if (map.get("remindend") != null) {
                Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, remindEnd);
                map.put("remindend", sdf.format(c.getTime()));
            }
        }

        Wrapper<YonghuEntity> wrapper = new EntityWrapper<YonghuEntity>();
        if (map.get("remindstart") != null) {
            wrapper.ge(columnName, map.get("remindstart"));
        }
        if (map.get("remindend") != null) {
            wrapper.le(columnName, map.get("remindend"));
        }

        int count = yonghuService.selectCount(wrapper);
        return R.ok().put("count", count);
    }
}
