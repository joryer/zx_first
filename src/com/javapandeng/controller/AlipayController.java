package com.javapandeng.controller;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.javapandeng.po.ItemOrder;
import com.javapandeng.service.ItemOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/alipay")
public class AlipayController {

    @Autowired
    private ItemOrderService itemOrderService;

    private static final String SIGN_TYPE = "RSA2";
    private static final String CHARSET = "UTF-8";

    // 支付宝网关（固定，注意是沙箱环境）
    private String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";

    // 回调地址（注意修改为你的实际域名）
//    private String notifyUrl = "http://me5a6bdc.natappfree.cc/alipay/notify";
//    private String returnUrl = "http://me5a6bdc.natappfree.cc/alipay/return";


    private String notifyUrl = "http://y6488ff2.natappfree.cc/alipay/notify";
    private String returnUrl = "http://y6488ff2.natappfree.cc/alipay/return";

    // APPID
    private String appId = "9021000149683376";

    // 商户私钥
    private String merchantPrivateKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCVlQ8pgcLuHMr9MNXLthJzqzq7q+Am/YvYsUV44MHr+YzXv+lpr5XUUartPDGGE0UIhJ5YyaeA1fQBip842/a+XUFsp/Qj5eU+nRFFSs+JUuZSx0keLLBJTTUQCKQbXcBn9we0iA5BV8OhR1O8EuEB10An/gLX20qPXsr2YbajJpgVfCCwjHXCIZTqMA/ap6YXRVJQEIqsol/b57vDwcieEBvPRvMsn+kCuUKXOaFjumEtgpH6JLUdb+AUjS6S6Kl1RCnh516RNx5lUHWbi1SJjiuO5rZht3DRfAh/GhSkkJQaySV86c2297wctZ+3Dglb7GBNb1j92SZdzPpvOv67AgMBAAECggEAZIGCbY497wYzskoU7UrKPSQpU55Z/3jPdWsvVdgXFLpZ00Gk0RlkoAO7yKlwUTkzYlTRnLDqNpwL1tlQwMCzmxdH9X0ogtJe5WJeD2QD7K5iCe7Th03ZqXcSF1LnCWhF9tU6PShKA8e3r+8gKTe6LiV2eyimumkjQRAdac0gDaDA+1oFi1GPGWlKv2psGHi/+plSPoqVYbeWF2r1c7vausCOoDricuRsthn7qM92AlFA87b57mccaxivcd3iwodsGLsZDgAfivWrMAVOFdWG5HxLMX0RsA7eFOfrbbeUl0jGZfbHDwzSROvd63Dao3yhTxPH8ds1qWvWp2T8MhqJ0QKBgQDdtjVFwi0y7GN8CS8jXYErOO8JOdK3+AG3xcDuqF2DDeMo13q1QQS4VD1CE9ra6TT6T+RmQ1HkSKgiGFwOxUe6lO4hebesw0Y/K6OEl7iCINqYRGgj7ajl2FahRu2pj9bls1k+UBcm2//nEd1NlcYdWqliD1cYtC+KFbz4miAtkwKBgQCstywDvYaoOTpKkbAxmd7EYQA1+/0Mgg48ySIdwSPmvZPqp+MzlE4EemEWLPlnxW7d7XLWq9Xr1X0oJ6hupm1AtQGpdB1cenf3cMkDt2IgsD9yEtb3WM4xGNF//7lL4t26J57k1U5nMslyXffzsU3wq0pP8U10K4oirBHG4GtjOQKBgQCWLnuNgketq/SDq5Dzqr35cjpxDGsRVPyM6HaU8xVM1dZe7v9e0ekJl35bSSnBiaDqQb3cC5PoR9MkLU4Gb1n0KDfaEyH489mcpsm/4ioIc4q/A+9rDuyOrOmZm3sXlaiitcco74WPPAzvD+nRSTgG4EfGdc+wmzVsmucDmxta4wKBgDbO5cPGF/44MtxJAS2sU3nkAkofTfzzJIt7lDz29mqZjF/xqPLMRDm9kCOWYArjJzx7xm6DFx6An/fnJdb/LzpSdlWMyGh5YKp/+voX7qbK50dO3TKe1sfTxV+mCeof8xbIze52Fiw/fJezZCTMBhyybqGRxG9yBaLdEcMXolxZAoGBAIax45Ar8T/pCXT37Age9knZi8kahXYs+wBd0Sd5bWBaaYjc6997vxmDPj/ErSwp0/bNS7jj0Z0rFAXPVl4FjJzr8BVLQeJmfdfT3M9xP2xawZUwKIOIHmdwvBv5DkKi+8xuxPI3L6udQo1GlZBH1LxwzHRJ2xKfKlQTUbmOyfkC";

    // 支付宝公钥
    private String alipayPublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAnXLgtheqrnP+cuaQiH0oNm2BBQU5Wpo8XW0oFZ4GuIX/pXXgoSQielePlTTPhKoD9vNat6bFYIJ23TA7RInHpTCqfFEo6INKKiqq19epLr0I8oupi+SBhNQsTF/q70vD1m/yXpeDLbmKGTlF3Y3rWESsHe7/yEtsFp8z6D0w1mNGOe6SAzomA5F4uzxXENkKHLeBLVrPTUcm/lqCePPe6+4Bwi6+Rwt5jPT2Mnly81f1yCU0oGI4NRnL1Ol6ZXrtUTumYNPBEoxUx19QvOSnuBeiN4l468XSWiHaCTBAOaxFWFv/ENmDSJXsjSzadfzrDGHLXpHODEKdhanw8JRTKwIDAQAB";

    @RequestMapping("/test")
    public String testPage() {
        return "pay/test_pay";
    }

    @RequestMapping(value = "/test_config", produces = "text/plain;charset=utf-8")
    @ResponseBody
    public String testConfig() {
        StringBuilder info = new StringBuilder();
        info.append("=== 支付宝配置信息 ===\n");
        info.append("网关: ").append(gatewayUrl).append("\n");
        info.append("APPID: ").append(appId).append("\n");
        info.append("商户私钥长度: ").append(merchantPrivateKey.length()).append("\n");
        info.append("支付宝公钥长度: ").append(alipayPublicKey.length()).append("\n");
        return info.toString();
    }

    @RequestMapping("/pay")
    public void pay(String outTradeNo, String totalAmount, String subject, HttpServletResponse response) throws IOException {
        try {
            // 参数验证
            if (outTradeNo == null || totalAmount == null) {
                response.setContentType("text/html;charset=" + CHARSET);
                response.getWriter().write("订单号和金额不能为空");
                return;
            }

            // 如果subject为空，设置默认值
            if (subject == null || subject.trim().isEmpty()) {
                subject = "水果商城订单";
            }

            // 打印接收到的参数
            System.out.println("订单号: " + outTradeNo);
            System.out.println("金额: " + totalAmount);
            System.out.println("商品名称: " + subject);

            // 1. 创建AlipayClient实例
            AlipayClient alipayClient = new DefaultAlipayClient(
                    gatewayUrl,
                    appId,
                    merchantPrivateKey,
                    "json",
                    CHARSET,
                    alipayPublicKey,
                    SIGN_TYPE
            );

            // 2. 创建API对应的request
            AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
            alipayRequest.setReturnUrl(returnUrl);
            alipayRequest.setNotifyUrl(notifyUrl);

            // 3. 构建订单参数
            String bizContent = String.format("{" +
                    "\"out_trade_no\":\"%s\"," +
                    "\"total_amount\":\"%s\"," +
                    "\"subject\":\"%s\"," +
                    "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"" +
                    "}", outTradeNo, totalAmount, subject);

            alipayRequest.setBizContent(bizContent);

            // 4. 调用SDK生成表单
            String form = alipayClient.pageExecute(alipayRequest).getBody();

            // 5. 输出表单
            response.setContentType("text/html;charset=" + CHARSET);
            response.getWriter().write(form);
            response.getWriter().flush();
            response.getWriter().close();

        } catch (AlipayApiException e) {
            response.setContentType("text/html;charset=" + CHARSET);
            response.getWriter().write("支付宝支付请求失败：" + e.getMessage());
            e.printStackTrace();
            response.getWriter().flush();
            response.getWriter().close();
        }
    }

    @RequestMapping("/notify")
    @ResponseBody
    public String notify(HttpServletRequest request) {
        // 获取支付宝POST过来反馈信息
        Map<String,String> params = new HashMap<>();
        Map<String,String[]> requestParams = request.getParameterMap();
        for (String name : requestParams.keySet()) {
            String[] values = requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
            }
            params.put(name, valueStr);
        }

        try {
            // 验证签名
            boolean signVerified = AlipaySignature.rsaCheckV1(params, alipayPublicKey, CHARSET, SIGN_TYPE);
            if(signVerified) {
                // 商户订单号
                String out_trade_no = request.getParameter("out_trade_no");
                // 支付宝交易号
                String trade_no = request.getParameter("trade_no");
                // 交易状态
                String trade_status = request.getParameter("trade_status");

                if ("TRADE_SUCCESS".equals(trade_status)) {
                    // 支付成功，更新订单状态为已支付待发货
                    String sql = "select * from item_order where code='" + out_trade_no + "'";
                    ItemOrder order = itemOrderService.getBySqlReturnEntity(sql);
                    if (order != null && order.getStatus() == 0) {  // 只有未支付的订单才更新
                        order.setStatus(2);  // 设置为已支付待发货状态
                        itemOrderService.updateById(order);
                    }
                }
                return "success";
            } else {
                return "fail";
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
            return "fail";
        }
    }

    private String getBaseUrl(HttpServletRequest request) {
        String scheme = request.getScheme();
        String serverName = request.getServerName();
        int port = request.getServerPort();
        String contextPath = request.getContextPath();
        
        return scheme + "://" + serverName + 
               (port == 80 || port == 443 ? "" : ":" + port) + 
               contextPath;
    }

    @PostConstruct
    public void init() {
        // 这些URL会在Controller初始化时设置，而不是写死
        String baseUrl = "http://y6488ff2.natappfree.cc/test1_war_exploded";
        this.notifyUrl = baseUrl + "/alipay/notify";
        this.returnUrl = baseUrl + "/alipay/return";
    }

    @RequestMapping("/return")
    public String returnUrl(HttpServletRequest request) {
        // 获取支付宝GET过来反馈信息
        Map<String,String> params = new HashMap<>();
        Map<String,String[]> requestParams = request.getParameterMap();
        for (String name : requestParams.keySet()) {
            String[] values = requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
            }
            params.put(name, valueStr);
        }

        try {
            // 验证签名
            boolean signVerified = AlipaySignature.rsaCheckV1(params, alipayPublicKey, CHARSET, SIGN_TYPE);
            if(signVerified) {
                // 商户订单号
                String out_trade_no = request.getParameter("out_trade_no");
                // 支付宝交易号
                String trade_no = request.getParameter("trade_no");

                // 更新订单状态为已支付待发货
                String sql = "select * from item_order where code='" + out_trade_no + "'";
                ItemOrder order = itemOrderService.getBySqlReturnEntity(sql);
                if (order != null && order.getStatus() == 0) {  // 只有未支付的订单才更新
                    order.setStatus(2);  // 设置为已支付待发货状态
                    itemOrderService.updateById(order);
                }
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }

        // 跳转到正确的订单页面URL
        return "redirect:http://y6488ff2.natappfree.cc/test1_war_exploded/itemOrder/my";
    }
}