package com.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.entity.AddressEntity;
import com.entity.CartEntity;
import com.entity.OrdersEntity;
import com.entity.vo.OrdersVO1;
import com.entity.view.OrdersView;
import com.service.AddressService;
import com.service.CartService;
import com.service.OrdersService;
import com.service.ShangpinxinxiService;
import com.service.TokenService;
import com.utils.AuthHelper;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    private static final String STATUS_PENDING_PAYMENT = "待支付";
    private static final String STATUS_PENDING_REVIEW = "待审核";
    private static final String STATUS_PENDING_DELIVERY = "待发货";
    private static final String STATUS_SHIPPED = "已发货";
    private static final String STATUS_COMPLETED = "已完成";
    private static final String STATUS_CANCELLED = "已取消";
    private static final String STATUS_REJECTED = "审核驳回";

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private ShangpinxinxiService shangpinxinxiService;

    @Autowired
    private CartService cartService;

    @Autowired
    private AddressService addressService;

    @Autowired
    private TokenService tokenService;

    private Long getUserIdFromSessionOrToken(HttpServletRequest request) {
        return AuthHelper.resolveUserId(request, tokenService);
    }

    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, OrdersEntity orders, HttpServletRequest request) {
        Object roleObj = request.getSession().getAttribute("role");
        if (roleObj == null || !roleObj.toString().equals("管理员")) {
            Object userIdObj = request.getSession().getAttribute("userId");
            if (userIdObj != null) {
                orders.setUserid((Long) userIdObj);
            }
        }
        EntityWrapper<OrdersVO1> ew = new EntityWrapper<>();
        if (params.get("status") != null && StringUtils.isNotBlank(params.get("status").toString())) {
            ew.eq("status", params.get("status"));
        }
        PageUtils page = ordersService.queryOrders(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, orders), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, OrdersEntity orders, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        EntityWrapper<OrdersEntity> ew = new EntityWrapper<OrdersEntity>();
        if (userId != null) {
            ew.eq("userid", userId);
        }
        ew.orderBy("addtime", false);
        PageUtils page = ordersService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, orders), params), params));
        return R.ok().put("data", page);
    }

    @RequestMapping("/lists")
    public R list(OrdersEntity orders) {
        EntityWrapper<OrdersEntity> ew = new EntityWrapper<OrdersEntity>();
        ew.allEq(MPUtil.allEQMapPre(orders, "orders"));
        return R.ok().put("data", ordersService.selectListView(ew));
    }

    @RequestMapping("/query")
    public R query(OrdersEntity orders) {
        EntityWrapper<OrdersEntity> ew = new EntityWrapper<OrdersEntity>();
        ew.allEq(MPUtil.allEQMapPre(orders, "orders"));
        OrdersView ordersView = ordersService.selectView(ew);
        return R.ok("查询订单成功").put("data", ordersView);
    }

    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        OrdersEntity orders = ordersService.selectById(id);
        return R.ok().put("data", orders);
    }

    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        OrdersEntity orders = ordersService.selectById(id);
        return R.ok().put("data", orders);
    }

    @RequestMapping("/save")
    public R save(@RequestBody OrdersEntity orders, HttpServletRequest request) {
        orders.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
        orders.setUserid((Long) request.getSession().getAttribute("userId"));
        if (orders.getStatus() == null) {
            orders.setStatus(STATUS_PENDING_PAYMENT);
        }
        ordersService.insert(orders);
        return R.ok();
    }

    @RequestMapping("/add")
    public R add(@RequestBody OrdersEntity orders, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }
        orders.setId(new Date().getTime() + new Double(Math.floor(Math.random() * 1000)).longValue());
        orders.setUserid(userId);
        if (orders.getStatus() == null) {
            orders.setStatus(STATUS_PENDING_PAYMENT);
        }
        if (orders.getTotal() == null && orders.getPrice() != null && orders.getBuynumber() != null) {
            orders.setTotal(orders.getPrice() * orders.getBuynumber());
        }
        ordersService.insert(orders);
        return R.ok();
    }

    @RequestMapping("/update")
    public R update(@RequestBody OrdersEntity orders, HttpServletRequest request) {
        if (STATUS_SHIPPED.equals(orders.getStatus()) || STATUS_COMPLETED.equals(orders.getStatus())) {
            orders.setOverTime(new Date());
        }
        ordersService.updateById(orders);
        return R.ok();
    }

    @RequestMapping("/review/{orderId}")
    public R review(@PathVariable("orderId") String orderId, @RequestBody Map<String, Object> params) {
        String action = params.get("action") == null ? "" : params.get("action").toString();
        EntityWrapper<OrdersEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("orderid", orderId);
        List<OrdersEntity> orderList = ordersService.selectList(wrapper);
        if (orderList == null || orderList.isEmpty()) {
            return R.error("未找到订单");
        }
        for (OrdersEntity order : orderList) {
            if (!STATUS_PENDING_REVIEW.equals(order.getStatus())) {
                continue;
            }
            if ("approve".equalsIgnoreCase(action)) {
                order.setStatus(STATUS_PENDING_DELIVERY);
                shangpinxinxiService.updateSalesColume(order.getGoodname(), order.getBuynumber());
            } else if ("reject".equalsIgnoreCase(action)) {
                order.setStatus(STATUS_REJECTED);
                order.setOverTime(new Date());
            } else {
                return R.error("审核动作不正确");
            }
            ordersService.updateById(order);
        }
        return R.ok();
    }

    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        ordersService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    @RequestMapping("/checkout")
    public R checkout(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }

        String orderAddress;
        Long addressId = params.get("addressId") != null ? Long.valueOf(params.get("addressId").toString()) : null;
        Integer payType = params.get("payType") != null ? Integer.valueOf(params.get("payType").toString()) : 1;

        if (addressId != null) {
            AddressEntity addr = addressService.selectById(addressId);
            if (addr == null || !addr.getUserid().equals(userId)) {
                return R.error("地址不存在或不属于当前用户");
            }
            orderAddress = addr.getName() + " " + addr.getPhone() + " " + addr.getAddress();
        } else {
            EntityWrapper<AddressEntity> addrWrapper = new EntityWrapper<>();
            addrWrapper.eq("isdefault", "是").eq("userid", userId);
            AddressEntity defaultAddr = addressService.selectOne(addrWrapper);
            if (defaultAddr == null) {
                return R.error("请先添加收货地址");
            }
            orderAddress = defaultAddr.getName() + " " + defaultAddr.getPhone() + " " + defaultAddr.getAddress();
        }

        EntityWrapper<CartEntity> cartWrapper = new EntityWrapper<>();
        cartWrapper.eq("userid", userId);
        List<CartEntity> cartList = cartService.selectList(cartWrapper);
        if (cartList == null || cartList.isEmpty()) {
            return R.error("购物车为空");
        }

        String orderIdPrefix = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        int index = 0;
        float orderTotal = 0F;
        List<OrdersEntity> orderList = new ArrayList<>();

        for (CartEntity cartItem : cartList) {
            OrdersEntity order = new OrdersEntity();
            order.setId(new Date().getTime() + (index++));
            order.setOrderid(orderIdPrefix + String.format("%04d", index));
            order.setTablename("shangpinxinxi");
            order.setUserid(userId);
            order.setGoodid(cartItem.getGoodid());
            order.setGoodname(cartItem.getGoodname());
            order.setPicture(cartItem.getPicture());
            order.setBuynumber(cartItem.getBuynumber());
            order.setPrice(cartItem.getPrice());
            order.setTotal(cartItem.getPrice() * cartItem.getBuynumber());
            order.setType(payType);
            order.setStatus(STATUS_PENDING_PAYMENT);
            order.setAddress(orderAddress);
            order.setAddtime(new Date());
            ordersService.insert(order);
            orderTotal += order.getTotal();
            orderList.add(order);
        }

        cartService.delete(new EntityWrapper<CartEntity>().eq("userid", userId));

        return R.ok().put("data", orderList).put("orderTotal", orderTotal).put("status", STATUS_PENDING_PAYMENT);
    }

    @RequestMapping("/pay")
    public R pay(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }

        String orderId = params.get("orderId") == null ? null : params.get("orderId").toString();
        if (StringUtils.isBlank(orderId)) {
            return R.error("订单号不能为空");
        }

        EntityWrapper<OrdersEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("orderid", orderId).eq("userid", userId);
        List<OrdersEntity> orderList = ordersService.selectList(wrapper);
        if (orderList == null || orderList.isEmpty()) {
            return R.error("未找到订单");
        }

        for (OrdersEntity order : orderList) {
            if (STATUS_CANCELLED.equals(order.getStatus())) {
                return R.error("订单已取消，无法支付");
            }
            if (!STATUS_PENDING_PAYMENT.equals(order.getStatus())) {
                continue;
            }
            order.setStatus(STATUS_PENDING_REVIEW);
            ordersService.updateById(order);
        }
        return R.ok("支付成功，订单已进入待审核");
    }

    @RequestMapping("/confirm/{orderId}")
    public R confirmReceive(@PathVariable("orderId") String orderId, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }
        EntityWrapper<OrdersEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("orderid", orderId).eq("userid", userId);
        List<OrdersEntity> orderList = ordersService.selectList(wrapper);
        if (orderList == null || orderList.isEmpty()) {
            return R.error("未找到订单");
        }
        for (OrdersEntity order : orderList) {
            if (!STATUS_SHIPPED.equals(order.getStatus())) {
                return R.error("只有已发货订单可以确认收货");
            }
            order.setStatus(STATUS_COMPLETED);
            order.setOverTime(new Date());
            ordersService.updateById(order);
        }
        return R.ok("确认收货成功");
    }

    @RequestMapping("/cancel/{orderId}")
    public R cancel(@PathVariable("orderId") String orderId, HttpServletRequest request) {
        Long userId = getUserIdFromSessionOrToken(request);
        if (userId == null) {
            return R.error("请先登录");
        }
        EntityWrapper<OrdersEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("orderid", orderId).eq("userid", userId);
        List<OrdersEntity> orderList = ordersService.selectList(wrapper);
        if (orderList == null || orderList.isEmpty()) {
            return R.error("未找到订单");
        }
        for (OrdersEntity order : orderList) {
            if (!(STATUS_PENDING_PAYMENT.equals(order.getStatus()) || STATUS_PENDING_REVIEW.equals(order.getStatus()))) {
                return R.error("当前订单状态不允许取消");
            }
            order.setStatus(STATUS_CANCELLED);
            order.setOverTime(new Date());
            ordersService.updateById(order);
        }
        return R.ok("订单已取消");
    }

    @RequestMapping("/remind/{columnName}/{type}")
    public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request,
                         @PathVariable("type") String type, @RequestParam Map<String, Object> map) {
        map.put("column", columnName);
        map.put("type", type);

        if (type.equals("2")) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Calendar c = Calendar.getInstance();
            Date remindStartDate = null;
            Date remindEndDate = null;
            if (map.get("remindstart") != null) {
                Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, remindStart);
                remindStartDate = c.getTime();
                map.put("remindstart", sdf.format(remindStartDate));
            }
            if (map.get("remindend") != null) {
                Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
                c.setTime(new Date());
                c.add(Calendar.DAY_OF_MONTH, remindEnd);
                remindEndDate = c.getTime();
                map.put("remindend", sdf.format(remindEndDate));
            }
        }

        Wrapper<OrdersEntity> wrapper = new EntityWrapper<OrdersEntity>();
        if (map.get("remindstart") != null) {
            wrapper.ge(columnName, map.get("remindstart"));
        }
        if (map.get("remindend") != null) {
            wrapper.le(columnName, map.get("remindend"));
        }
        Object roleObj = request.getSession().getAttribute("role");
        if (roleObj == null || !roleObj.toString().equals("管理员")) {
            Object userIdObj = request.getSession().getAttribute("userId");
            if (userIdObj != null) {
                wrapper.eq("userid", (Long) userIdObj);
            }
        }

        int count = ordersService.selectCount(wrapper);
        return R.ok().put("count", count);
    }
}
