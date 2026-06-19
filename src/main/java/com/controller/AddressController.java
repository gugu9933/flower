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
import com.entity.AddressEntity;
import com.entity.view.AddressView;
import com.service.AddressService;
import com.service.TokenService;
import com.utils.AuthHelper;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    private AddressService addressService;

    @Autowired
    private TokenService tokenService;

    private Long getUserIdFromSessionOrToken(HttpServletRequest request) {
        return AuthHelper.resolveUserId(request, tokenService);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, AddressEntity address, HttpServletRequest request) {
        Object role = request.getSession().getAttribute("role");
        if (role == null || !"管理员".equals(role.toString())) {
            Object userId = request.getSession().getAttribute("userId");
            if (userId instanceof Long) {
                address.setUserid((Long) userId);
            }
        }
        EntityWrapper<AddressEntity> ew = new EntityWrapper<AddressEntity>();
        PageUtils page = addressService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, address), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, AddressEntity address, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId != null) {
            address.setUserid(userId);
        }
        EntityWrapper<AddressEntity> ew = new EntityWrapper<AddressEntity>();
        PageUtils page = addressService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, address), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R lists(AddressEntity address) {
        EntityWrapper<AddressEntity> ew = new EntityWrapper<AddressEntity>();
        ew.allEq(MPUtil.allEQMapPre(address, "address"));
        return R.ok().put("data", addressService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(AddressEntity address) {
        EntityWrapper<AddressEntity> ew = new EntityWrapper<AddressEntity>();
        ew.allEq(MPUtil.allEQMapPre(address, "address"));
        AddressView addressView = addressService.selectView(ew);
        return R.ok("查询地址成功").put("data", addressView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        AddressEntity address = addressService.selectById(id);
        return R.ok().put("data", address);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        AddressEntity address = addressService.selectById(id);
        return R.ok().put("data", address);
    }

    @RequestMapping("/save")
    public R save(@RequestBody AddressEntity address, HttpServletRequest request) {
        address.setId(new Date().getTime() + (long) Math.floor(Math.random() * 1000));
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }
        address.setUserid(userId);
        if ("是".equals(address.getIsdefault())) {
            addressService.updateForSet("isdefault='否'", new EntityWrapper<AddressEntity>().eq("userid", userId));
        }
        addressService.insert(address);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody AddressEntity address, HttpServletRequest request) {
        address.setId(new Date().getTime() + (long) Math.floor(Math.random() * 1000));
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }
        address.setUserid(userId);
        if ("是".equals(address.getIsdefault())) {
            addressService.updateForSet("isdefault='否'", new EntityWrapper<AddressEntity>().eq("userid", userId));
        }
        addressService.insert(address);
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody AddressEntity address, HttpServletRequest request) {
        if ("是".equals(address.getIsdefault())) {
            Object userId = request.getSession().getAttribute("userId");
            addressService.updateForSet("isdefault='否'", new EntityWrapper<AddressEntity>().eq("userid", userId));
        }
        addressService.updateById(address);
        return R.ok();
    }

    @RequestMapping("/default")
    public R defaultAddress(HttpServletRequest request) {
        Object userId = request.getSession().getAttribute("userId");
        Wrapper<AddressEntity> wrapper = new EntityWrapper<AddressEntity>().eq("isdefault", "是").eq("userid", userId);
        AddressEntity address = addressService.selectOne(wrapper);
        return R.ok().put("data", address);
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        addressService.deleteBatchIds(Arrays.asList(ids));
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

        Wrapper<AddressEntity> wrapper = new EntityWrapper<AddressEntity>();
        if (map.get("remindstart") != null) {
            wrapper.ge(columnName, map.get("remindstart"));
        }
        if (map.get("remindend") != null) {
            wrapper.le(columnName, map.get("remindend"));
        }
        Object role = request.getSession().getAttribute("role");
        if (role == null || !"管理员".equals(role.toString())) {
            Object userId = request.getSession().getAttribute("userId");
            if (userId instanceof Long) {
                wrapper.eq("userid", (Long) userId);
            }
        }

        int count = addressService.selectCount(wrapper);
        return R.ok().put("count", count);
    }
}
