package com.controller;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.entity.CartEntity;
import com.entity.view.CartView;
import com.service.CartService;
import com.service.TokenService;
import com.utils.AuthHelper;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;

@RestController
@RequestMapping("/cart")
public class CartController {
    private static final String ROLE_ADMIN = "管理员";

    @Autowired
    private CartService cartService;

    @Autowired
    private TokenService tokenService;

    private Long getUserIdFromSessionOrToken(HttpServletRequest request) {
        return AuthHelper.resolveUserId(request, tokenService);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, CartEntity cart, HttpServletRequest request) {
        Object role = request.getSession().getAttribute("role");
        if (role == null || !ROLE_ADMIN.equals(String.valueOf(role))) {
            Long userId = getUserIdFromSessionOrToken(request);
            if (userId != null) {
                cart.setUserid(userId);
            }
        }
        EntityWrapper<CartEntity> ew = new EntityWrapper<CartEntity>();
        PageUtils page = cartService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cart), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, CartEntity cart, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        EntityWrapper<CartEntity> ew = new EntityWrapper<CartEntity>();
        ew.eq("userid", userId);
        PageUtils page = cartService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cart), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R lists(CartEntity cart) {
        EntityWrapper<CartEntity> ew = new EntityWrapper<CartEntity>();
        ew.allEq(MPUtil.allEQMapPre(cart, "cart"));
        return R.ok().put("data", cartService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(CartEntity cart) {
        EntityWrapper<CartEntity> ew = new EntityWrapper<CartEntity>();
        ew.allEq(MPUtil.allEQMapPre(cart, "cart"));
        CartView cartView = cartService.selectView(ew);
        return R.ok("查询购物车成功").put("data", cartView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        CartEntity cart = cartService.selectById(id);
        return R.ok().put("data", cart);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        CartEntity cart = cartService.selectById(id);
        return R.ok().put("data", cart);
    }

    @RequestMapping("/save")
    public R save(@RequestBody CartEntity cart, HttpServletRequest request) {
        cart.setId(new Date().getTime() + (long) Math.floor(Math.random() * 1000));
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        cart.setUserid(userId);
        cartService.insert(cart);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody CartEntity cart, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        if (cart.getGoodid() == null) {
            return R.error("商品不存在");
        }
        cart.setId(new Date().getTime() + (long) Math.floor(Math.random() * 1000));
        cart.setUserid(userId);
        cart.setTablename(cart.getTablename() == null ? "shangpinxinxi" : cart.getTablename());
        cart.setBuynumber(cart.getBuynumber() == null || cart.getBuynumber() < 1 ? 1 : cart.getBuynumber());

        EntityWrapper<CartEntity> wrapper = new EntityWrapper<CartEntity>();
        wrapper.eq("userid", userId).eq("goodid", cart.getGoodid());
        CartEntity existing = cartService.selectOne(wrapper);
        if (existing != null) {
            existing.setBuynumber((existing.getBuynumber() == null ? 0 : existing.getBuynumber()) + cart.getBuynumber());
            if (cart.getPrice() != null) {
                existing.setPrice(cart.getPrice());
            }
            if (cart.getGoodname() != null) {
                existing.setGoodname(cart.getGoodname());
            }
            if (cart.getPicture() != null) {
                existing.setPicture(cart.getPicture());
            }
            cartService.updateById(existing);
        } else {
            cartService.insert(cart);
        }
        return R.ok("已加入购物车");
    }

    @RequestMapping("/update")
    public R update(@RequestBody CartEntity cart, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        CartEntity current = cartService.selectById(cart.getId());
        if (current == null) {
            return R.error("购物车记录不存在");
        }
        if (!ROLE_ADMIN.equals(String.valueOf(request.getSession().getAttribute("role"))) && !userId.equals(current.getUserid())) {
            return R.error(403, "无权修改该购物车记录");
        }
        cart.setUserid(current.getUserid());
        cartService.updateById(cart);
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        cartService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/remind/{columnName}/{type}")
    public R remindCount(@PathVariable("columnName") String columnName,
                         HttpServletRequest request,
                         @PathVariable("type") String type,
                         @RequestParam Map<String, Object> map) {
        map.put("column", columnName);
        map.put("type", type);

        if ("2".equals(type)) {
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

        Wrapper<CartEntity> wrapper = new EntityWrapper<CartEntity>();
        if (map.get("remindstart") != null) {
            wrapper.ge(columnName, map.get("remindstart"));
        }
        if (map.get("remindend") != null) {
            wrapper.le(columnName, map.get("remindend"));
        }
        Object role = request.getSession().getAttribute("role");
        if (role == null || !ROLE_ADMIN.equals(String.valueOf(role))) {
            Long userId = getUserIdFromSessionOrToken(request);
            if (userId != null) {
                wrapper.eq("userid", userId);
            }
        }

        int count = cartService.selectCount(wrapper);
        return R.ok().put("count", count);
    }
}
