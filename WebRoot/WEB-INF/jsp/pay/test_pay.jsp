<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>支付宝支付测试</title>
    <style>
        .container {
            width: 600px;
            margin: 50px auto;
            padding: 20px;
            border: 1px solid #ddd;
            border-radius: 5px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: inline-block;
            width: 100px;
        }
        .form-group input {
            width: 300px;
            padding: 5px;
        }
        .btn {
            background: #1890ff;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 4px;
            cursor: pointer;
        }
        .test-account {
            margin-top: 20px;
            padding: 15px;
            background: #f5f5f5;
            border-radius: 4px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>支付宝沙箱支付测试</h2>
        <form action="${pageContext.request.contextPath}/pay" method="post">
            <div class="form-group">
                <label>订单号：</label>
                <input type="text" name="outTradeNo" value="test_<%= System.currentTimeMillis() %>" readonly>
            </div>
            <div class="form-group">
                <label>商品名称：</label>
                <input type="text" name="subject" value="测试商品" required>
            </div>
            <div class="form-group">
                <label>支付金额：</label>
                <input type="number" name="totalAmount" value="0.01" step="0.01" required>
            </div>
            <div class="form-group">
                <button type="submit" class="btn">立即支付</button>
            </div>
        </form>

        <div class="test-account">
            <h3>沙箱账号信息：</h3>
            <p>买家账号：yehjjm7030@sandbox.com</p>
            <p>登录密码：111111</p>
            <p>支付密码：111111</p>
        </div>
    </div>
</body>
</html> 