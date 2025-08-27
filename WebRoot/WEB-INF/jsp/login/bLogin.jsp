<%--
  Created by IntelliJ IDEA.
  User: 86177
  Date: 2025/6/13
  Time: 下午5:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>商家登录</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<%--    <link type="text/css" rel="stylesheet" href="${ctx}/resource/ml/css/style.css">--%>
<%--    <link type="text/css" rel="stylesheet" href="${ctx}/resource/css/pintuer.css">--%>
<%--    <link type="text/css" rel="stylesheet" href="${ctx}/resource/css/admin.css">--%>
<%--    <script src="${ctx}/resource/js/jquery.js"></script>--%>
<%--    <script src="${ctx}/resource/js/pintuer.js"></script>--%>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        body {
            background: linear-gradient(135deg, #1a2a6c, #b21f1f, #1a2a6c);
            background-size: 400% 400%;
            animation: gradientBG 15s ease infinite;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        @keyframes gradientBG {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        .container {
            display: flex;
            width: 900px;
            height: 550px;
            background: rgba(255, 255, 255, 0.9);
            border-radius: 20px;
            overflow: hidden;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
        }

        .brand-section {
            flex: 1;
            background: linear-gradient(45deg, #1a2a6c, #4a6fc5);
            color: white;
            padding: 50px 40px;
            display: flex;
            flex-direction: column;
            justify-content: center;
            position: relative;
            overflow: hidden;
        }

        .brand-section::before {
            content: "";
            position: absolute;
            top: -50%;
            left: -50%;
            width: 200%;
            height: 200%;
            background: radial-gradient(circle, rgba(255,255,255,0.1) 0%, rgba(255,255,255,0) 70%);
            transform: rotate(30deg);
        }

        .logo {
            display: flex;
            align-items: center;
            margin-bottom: 40px;
        }

        .logo i {
            font-size: 2.5rem;
            margin-right: 15px;
        }

        .logo h1 {
            font-size: 2rem;
            font-weight: 700;
        }

        .brand-content h2 {
            font-size: 2.2rem;
            margin-bottom: 20px;
            font-weight: 700;
        }

        .brand-content p {
            font-size: 1.1rem;
            line-height: 1.6;
            opacity: 0.9;
            margin-bottom: 30px;
        }


        .features li {
            margin-bottom: 15px;
            display: flex;
            align-items: center;
        }

        .features li i {
            margin-right: 10px;
            color: #4cd964;
            font-size: 1.2rem;
        }

        .login-section {
            flex: 1;
            padding: 60px 50px;
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .login-header {
            margin-bottom: 40px;
        }

        .login-header h2 {
            color: #1a2a6c;
            font-size: 2rem;
            margin-bottom: 10px;
        }

        .login-header p {
            color: #666;
        }

        .input-group {
            margin-bottom: 25px;
            position: relative;
        }

        .input-group i {
            position: absolute;
            left: 15px;
            top: 50%;
            transform: translateY(-50%);
            color: #777;
        }

        .input-group input {
            width: 100%;
            padding: 15px 15px 15px 45px;
            border: 1px solid #ddd;
            border-radius: 10px;
            font-size: 1rem;
            transition: all 0.3s;
        }

        .input-group input:focus {
            border-color: #1a2a6c;
            box-shadow: 0 0 0 2px rgba(26, 42, 108, 0.2);
            outline: none;
        }

        /* 添加按钮容器样式 */
        .btn-container {
            display: flex;
            justify-content: center;
            margin-bottom: 25px;
        }

        .remember input {
            margin-right: 8px;
        }

        .remember label {
            color: #555;
            font-size: 0.9rem;
        }

        .login-btn {
            background: linear-gradient(to right, #1a2a6c, #4a6fc5);
            color: white;
            border: none;
            padding: 15px 40px; /* 增加左右内边距使按钮更美观 */
            border-radius: 10px;
            font-size: 1.1rem;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .login-btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 7px 15px rgba(26, 42, 108, 0.3);
        }

        .signup-link {
            text-align: center;
            color: #555;
            font-size: 0.95rem;
        }

        .signup-link a {
            color: #1a2a6c;
            text-decoration: none;
            font-weight: 600;
            transition: color 0.3s;
        }

        .signup-link a:hover {
            color: #4a6fc5;
            text-decoration: underline;
        }

        @media (max-width: 768px) {
            .container {
                flex-direction: column;
                height: auto;
                max-width: 500px;
            }

            .brand-section {
                padding: 30px 25px;
            }

            .login-section {
                padding: 40px 30px;
            }
        }

    </style>
</head>
<body>
<div class="container">
    <div class="brand-section">
        <div class="logo">
            <i class="fas fa-store"></i>
            <h1>商户通</h1>
        </div>
        <div class="brand-content">
            <h2>商家管理平台</h2>
            <p>高效管理您的店铺、订单和客户，提升业务运营效率，让您的生意更上一层楼。</p>
        </div>
    </div>

    <div class="login-section">
        <div class="login-header">
            <h2>商家登录</h2>
            <p>欢迎回来，请登录您的账户</p>
        </div>

        <form action="${ctx}/login/butoLogin" method="post">
            <div class="input-group">
                <i class="fas fa-user"></i>
                <input type="text" name="userName" placeholder="用户名" required>
            </div>

            <div class="input-group">
                <i class="fas fa-lock"></i>
                <input type="password" name="passWord" placeholder="密码" required>
            </div>

            <!-- 使用按钮容器使登录按钮居中 -->
            <div class="btn-container">
                <button type="submit" class="login-btn">登录</button>
            </div>

            <div class="signup-link">
                还没有账户? <a href="#">立即注册</a>
            </div>
        </form>
    </div>
</div>

<script>
    // // 添加简单的表单验证
    // document.querySelector('form').addEventListener('submit', function(e) {
    //     const username = document.querySelector('input[type="text"]').value;
    //     const password = document.querySelector('input[type="password"]').value;
    //
    //     if (!username || !password) {
    //         e.preventDefault();
    //         alert('请输入用户名和密码');
    //     }
    // });

    // 添加按钮交互效果
    const loginBtn = document.querySelector('.login-btn');
    loginBtn.addEventListener('mousedown', () => {
        loginBtn.style.transform = 'translateY(0)';
    });

    loginBtn.addEventListener('mouseup', () => {
        loginBtn.style.transform = 'translateY(-3px)';
    });
</script>
</body>
</html>
