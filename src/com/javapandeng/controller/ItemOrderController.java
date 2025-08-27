package com.javapandeng.controller;

import com.alibaba.fastjson.JSONObject;
import com.javapandeng.base.BaseController;
import com.javapandeng.po.*;
import com.javapandeng.service.*;
import com.javapandeng.utils.Consts;
import com.javapandeng.utils.Pager;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 订单管理
 */
@Controller
@RequestMapping("/itemOrder")
public class ItemOrderController extends BaseController {
    @Autowired
    private ItemOrderService itemOrderService;
    //订单服务
    @Autowired
    private UserService userService;
    //用户服务
    @Autowired
    private CarService carService;
    //购物车服务
    @Autowired
    private OrderDetailService orderDetailService;
    @Autowired
    //商品服务
    private ItemService itemService;

    /**
     * 订单管理列表
     */
    @RequestMapping("/findBySql")
    public String findBySql(ItemOrder itemOrder, Model model){
        //分页查询
        String sql = "select * from item_order where 1=1 ";
        if(!(isEmpty(itemOrder.getCode()))){
            sql +=" and code like '%"+itemOrder.getCode()+"%' ";
        }
        sql += " order by id desc";
        Pager<ItemOrder> pagers = itemOrderService.findBySqlRerturnEntity(sql);
        model.addAttribute("pagers",pagers);
        //存储查询条件
        model.addAttribute("obj",itemOrder);
        return "itemOrder/itemOrder";
    }

    /**
     * 我的订单
     */
    @RequestMapping("/my")
    public String my(Model model, HttpServletRequest request){
        Object attribute = request.getSession().getAttribute(Consts.USERID);
        if(attribute==null){
            return "redirect:/login/uLogin";
        }
        Integer userId = Integer.valueOf(attribute.toString());
        //全部订单
        String sql = "select * from item_order where user_id="+userId+" order by id desc";
        List<ItemOrder> all = itemOrderService.listBySqlReturnEntity(sql);
        //未支付
        String sql1 = "select * from item_order where user_id="+userId+" and status=0 order by id desc";
        List<ItemOrder> wfz = itemOrderService.listBySqlReturnEntity(sql1);
        //已取消
        String sql2 = "select * from item_order where user_id="+userId+" and status=1 order by id desc";
        List<ItemOrder> yqx = itemOrderService.listBySqlReturnEntity(sql2);
        //已支付待发货
        String sql3 = "select * from item_order where user_id="+userId+" and status=2 order by id desc";
        List<ItemOrder> yzf = itemOrderService.listBySqlReturnEntity(sql3);
        //已发货待收货
        String sql4 = "select * from item_order where user_id="+userId+" and status=3 order by id desc";
        List<ItemOrder> dsh = itemOrderService.listBySqlReturnEntity(sql4);
        //已收货
        String sql5 = "select * from item_order where user_id="+userId+" and status=4 order by id desc";
        List<ItemOrder> ysh = itemOrderService.listBySqlReturnEntity(sql5);
        //将各类订单数据传递给模型
        model.addAttribute("all",all);
        model.addAttribute("wfz",wfz);
        model.addAttribute("yqx",yqx);
        model.addAttribute("yzf",yzf);
        model.addAttribute("dsh",dsh);
        model.addAttribute("ysh",ysh);
        return "itemOrder/my";
    }

    /**
     * 购物车结算提交
     */
    /**
     * 购物车结算提交处理
     * @param list 购物车商品列表
     * @param request HTTP请求
     * @return JSON响应结果
     */
    @RequestMapping("/exAdd")
    @ResponseBody
    public String exAdd(@RequestBody List<CarDto> list,HttpServletRequest request){
        //验证用户登录
        Object attribute = request.getSession().getAttribute(Consts.USERID);
        JSONObject js = new JSONObject();
        if(attribute==null){
            js.put(Consts.RES,0);
            return js.toJSONString();
        }
        //验证用户地址
        Integer userId = Integer.valueOf(attribute.toString());
        User byId = userService.getById(userId);
        if(StringUtils.isEmpty(byId.getAddress())){
            js.put(Consts.RES,2);
            return js.toJSONString();
        }
        //计算总金额
        List<Integer> ids = new ArrayList<>();
        BigDecimal to = new BigDecimal(0);
        for(CarDto c:list){
            ids.add(c.getId());
            Car load = carService.load(c.getId());
            to = to.add(new BigDecimal(load.getPrice()).multiply(new BigDecimal(c.getNum())));
            //计算总金额
        }
        //创建订单
        ItemOrder order = new ItemOrder();
        order.setStatus(0);
        order.setCode(getOrderNo());
        order.setIsDelete(0);
        order.setTotal(to.setScale(2,BigDecimal.ROUND_HALF_UP).toString());
        //保留两位小数，四舍五入
        order.setUserId(userId);
        order.setAddTime(new Date());
        itemOrderService.insert(order);

        //订单详情放入orderDetail，删除购物车
        if(!CollectionUtils.isEmpty(ids)){
            //检查购物车id列表是否为空
            //只有当购物车有商品时才执行后续逻辑
            for(CarDto c:list){
                Car load = carService.load(c.getId());
                //根据购物车id加载完整购物车记录，获取商品id，价格
                OrderDetail de = new OrderDetail();
                de.setItemId(load.getItemId());//设置商品id
                de.setOrderId(order.getId());
                de.setStatus(0);
                de.setNum(c.getNum());
                de.setTotal(String.valueOf(c.getNum()*load.getPrice()));//设置金额
                orderDetailService.insert(de);//保存到数据库
                //修改成交数
                Item load2 = itemService.load(load.getItemId());
                load2.setGmNum(load2.getGmNum()+c.getNum());
                itemService.updateById(load2);
                //删除购物车
                carService.deleteById(c.getId());
            }
        }
        js.put(Consts.RES,1);
        //设置响应状态
        return js.toJSONString();
        //转换为json字符串
    }


    /*订单号生成*/
    private static String date;
    //记录当前日期时间字符串
    private static long orderNum = 0L;
    //当前时间段的订单序号
    public static synchronized String getOrderNo(){
        //生成基于时间的唯一订单号，格式为yyyyMMddHHmm + 4位序号
        String str = new SimpleDateFormat("yyyyMMddHHmm").format(new Date());
        if(date==null||!date.equals(str)){
            date = str;     //更新当前时间
            orderNum = 0L;    //重置序号为0，如果是初始，重置序号
        }
        orderNum++;
        long orderNO = Long.parseLong(date)*10000;//为序号留4位空间
        orderNO += orderNum;
        return orderNO+"";
    }

    /**
     * 取消订单
     */
    @RequestMapping("/qx")
    public String qx(Integer id,Model model){
        ItemOrder obj =itemOrderService.load(id);
        //根据id加载订单
        obj.setStatus(1);
        itemOrderService.updateById(obj);
        //model废
        model.addAttribute("obj",obj);
        return "redirect:/itemOrder/my";
    }
    /**
     * 删除订单
     */
    @RequestMapping("/delete")
    @ResponseBody
    public String delete(Integer id) {
        try {
            itemOrderService.deleteById(id);
            return "success";
        } catch (Exception e) {
            return "fail";
        }
    }

    /**
     * 后台发货
     */
    @RequestMapping("/fh")
    public String fh(Integer id,Model model){
        ItemOrder obj =itemOrderService.load(id);
        obj.setStatus(3);
        itemOrderService.updateById(obj);
        model.addAttribute("obj",obj);
        return "redirect:/itemOrder/findBySql";
    }

    /**
     * 用户收货
     */
    @RequestMapping("/sh")
    public String sh(Integer id,Model model){
        ItemOrder obj =itemOrderService.load(id);
        obj.setStatus(4);
        itemOrderService.updateById(obj);
        model.addAttribute("obj",obj);
        return "redirect:/itemOrder/my";
    }

    /**
     * 用户评价入口
     */
    @RequestMapping("/pj")
    public String pj(Integer id,Model model){
        model.addAttribute("id",id);
        return "itemOrder/pj";
    }
}














