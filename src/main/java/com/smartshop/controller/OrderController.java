package com.smartshop.controller;

import com.smartshop.entity.Order;
import com.smartshop.entity.OrderItem;
import com.smartshop.entity.Product;
import com.smartshop.entity.User;
import com.smartshop.mapper.OrderMapper;
import com.smartshop.mapper.UserMapper;
import com.smartshop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ProductService productService;

    @PostMapping("/create")
    public String create(@RequestParam Integer productId,
                         @RequestParam(defaultValue = "1") Integer quantity,
                         @RequestParam String receiverName,
                         @RequestParam String receiverPhone,
                         @RequestParam String receiverAddress,
                         Principal principal) {

        User user = userMapper.findByUsername(principal.getName());
        Product product = productService.getById(productId);

        double price = product.getDiscount() != null && product.getDiscount() < 1.0
                ? Double.parseDouble(product.getDisplayPrice())
                : product.getPrice();

        Order order = new Order();
        order.setUserId(user.getId());
        order.setTotalAmount(price * quantity);
        order.setStatus("已下单");
        order.setReceiverName(receiverName);
        order.setReceiverPhone(receiverPhone);
        order.setReceiverAddress(receiverAddress);
        orderMapper.insertOrder(order);

        OrderItem item = new OrderItem();
        item.setOrderId(order.getId());
        item.setProductId(product.getId());
        item.setProductName(product.getName());
        item.setProductPhoto(product.getPhotoUrl());
        item.setPrice(price);
        item.setQuantity(quantity);
        orderMapper.insertOrderItem(item);

        return "redirect:/order/my";
    }

    @GetMapping("/my")
    public String myOrders(Principal principal, Model model) {
        User user = userMapper.findByUsername(principal.getName());
        List<Order> orders = orderMapper.findByUserId(user.getId());
        for (Order order : orders) {
            List<OrderItem> items = orderMapper.findItemsByOrderId(order.getId());
            model.addAttribute("items_" + order.getId(), items);
        }
        model.addAttribute("orders", orders);
        return "order/my";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Order order = orderMapper.findById(id);
        List<OrderItem> items = orderMapper.findItemsByOrderId(id);
        model.addAttribute("order", order);
        model.addAttribute("items", items);
        return "order/detail";
    }

    @GetMapping("/manage")
    public String manage(Model model) {
        List<Order> orders = orderMapper.findAll();
        for (Order order : orders) {
            User u = userMapper.findById(order.getUserId());
            List<OrderItem> items = orderMapper.findItemsByOrderId(order.getId());
            model.addAttribute("user_" + order.getId(), u);
            model.addAttribute("items_" + order.getId(), items);
        }
        model.addAttribute("orders", orders);
        return "order/manage";
    }

    @GetMapping("/updateStatus")
    public String updateStatus(@RequestParam Integer id, @RequestParam String status) {
        orderMapper.updateStatus(id, status);
        return "redirect:/order/manage";
    }

    /** 用户确认收货 */
    @PostMapping("/confirmReceipt")
    public String confirmReceipt(@RequestParam Integer id, Principal principal) {
        Order order = orderMapper.findById(id);
        if (order != null && "已发货".equals(order.getStatus())) {
            orderMapper.updateStatus(id, "已签收");
        }
        return "redirect:/order/my";
    }

    /** 退货申请页面 */
    @GetMapping("/return/{id}")
    public String returnPage(@PathVariable Integer id, Model model) {
        Order order = orderMapper.findById(id);
        List<OrderItem> items = orderMapper.findItemsByOrderId(id);
        model.addAttribute("order", order);
        model.addAttribute("items", items);
        return "order/return";
    }

    /** 提交退货申请 */
    @PostMapping("/returnRequest")
    public String returnRequest(@RequestParam Integer id,
                                @RequestParam String reason,
                                Principal principal) {
        Order order = orderMapper.findById(id);
        if (order != null && "已签收".equals(order.getStatus())) {
            orderMapper.updateStatus(id, "退货中");
            orderMapper.updateReturnReason(id, reason);
        }
        return "redirect:/order/my";
    }

    /** Admin处理退货：同意/拒绝 */
    @GetMapping("/handleReturn")
    public String handleReturn(@RequestParam Integer id,
                               @RequestParam String action,
                               @RequestParam(defaultValue = "") String reply) {
        Order order = orderMapper.findById(id);
        if (order != null && "退货中".equals(order.getStatus())) {
            if ("approve".equals(action)) {
                orderMapper.updateStatus(id, "已退货");
                if (!reply.isEmpty()) {
                    orderMapper.updateReturnReply(id, reply);
                }
            } else if ("reject".equals(action)) {
                orderMapper.updateStatus(id, "拒绝退货");
                orderMapper.updateReturnReply(id, reply.isEmpty() ? "退货申请未通过" : reply);
            }
        }
        return "redirect:/order/manage";
    }
}