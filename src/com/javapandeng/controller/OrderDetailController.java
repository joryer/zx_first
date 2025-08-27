package com.javapandeng.controller;

import com.javapandeng.po.OrderDetail;
import com.javapandeng.service.OrderDetailService;
import com.javapandeng.utils.Pager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 订单详情c层
 */
@Controller
@RequestMapping("/orderDetail")
public class OrderDetailController {

    @Autowired
    private OrderDetailService orderDetailService;

    @RequestMapping("/ulist")
    public String ulist(OrderDetail orderDetail, Model model){
        //分页查询
        String sql = "select * from order_detail  where order_id="+orderDetail.getOrderId();
        Pager<OrderDetail> pagers = orderDetailService.findBySqlRerturnEntity(sql);
        model.addAttribute("pagers",pagers);
        model.addAttribute("obj",orderDetail);
        return "orderDetail/ulist";
    }
//    @RequestMapping("/orderDetail/ulist")
//    public String orderDetailList(Integer orderId, Integer page, Model model) {
//        int pageSize = 10; // 每页10条
//        int curPage = (page == null || page < 1) ? 1 : page;
//        Pager<OrderDetail> pagers = orderDetailService.findBySqlRerturnEntity(orderId, curPage, pageSize);
//        model.addAttribute("pagers", pagers);
//        model.addAttribute("curPage", curPage);
//        model.addAttribute("pageNumber", pagers.getTotalPage());
//        model.addAttribute("obj", new OrderDetail(orderId));
//        return "orderDetail/ulist";
//    }
}
