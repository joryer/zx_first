<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="/common/taglibs.jsp"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>商家后台</title>
    <link rel="stylesheet" href="${ctx}/resource/css/pintuer.css">
    <link rel="stylesheet" href="${ctx}/resource/css/admin.css">
    <script src="${ctx}/resource/js/jquery.js"></script>
    <script src="${ctx}/resource/js/pintuer.js"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Noto+Sans+SC:wght@300;400;500;700&display=swap" rel="stylesheet">
    <style>
        :root {
            --sidebar-bg: #1a2a6c;
            --sidebar-hover: #2c3e9d;
            --primary-color: #4a6fc5;
            --secondary-color: #2ecc71;
            --warning-color: #f39c12;
            --danger-color: #e74c3c;
            --text-dark: #333;
            --text-light: #777;
            --border-color: #eee;
            --card-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
            --transition: all 0.3s ease;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Noto Sans SC', 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f5f7fa;
            color: var(--text-dark);
            display: flex;
            min-height: 100vh;
            overflow-x: hidden;
        }

        /* 侧边栏样式 */
        .sidebar {
            width: 260px;
            background: var(--sidebar-bg);
            color: white;
            height: 100vh;
            position: fixed;
            transition: var(--transition);
            z-index: 100;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.1);
        }

        .sidebar-header {
            padding: 25px 20px;
            border-bottom: 1px solid rgba(255, 255, 255, 0.1);
            display: flex;
            align-items: center;
        }

        .logo {
            display: flex;
            align-items: center;
        }

        .logo i {
            font-size: 28px;
            margin-right: 12px;
            color: #fff;
            background: rgba(255, 255, 255, 0.1);
            border-radius: 10px;
            padding: 10px;
        }

        .logo h1 {
            font-size: 20px;
            font-weight: 700;
        }

        .sidebar-menu {
            padding: 20px 0;
        }

        .menu-item {
            padding: 14px 25px;
            display: flex;
            align-items: center;
            cursor: pointer;
            transition: var(--transition);
            border-left: 4px solid transparent;
        }

        .menu-item:hover, .menu-item.active {
            background: var(--sidebar-hover);
            border-left: 4px solid var(--secondary-color);
        }

        .menu-item i {
            font-size: 18px;
            margin-right: 15px;
            width: 24px;
            text-align: center;
        }

        .menu-item span {
            font-size: 16px;
            font-weight: 500;
        }

        .menu-item a {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
            width: 100%;
        }

        /* 主内容区样式 */
        .main-content {
            flex: 1;
            margin-left: 260px;
            transition: var(--transition);
            padding: 20px;
            display: flex;
            flex-direction: column;
            height: calc(100vh - 40px);
        }

        /* 顶部导航栏 */
        .topbar {
            background: white;
            border-radius: 10px;
            padding: 15px 25px;
            margin-bottom: 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: var(--card-shadow);
            position: relative;
            z-index: 10;
        }

        .page-title {
            display: flex;
            align-items: center;
        }

        .head-l {
            display: flex;
            gap: 15px;
        }

        .button {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 8px 15px;
            border-radius: 6px;
            font-size: 14px;
            font-weight: 500;
            cursor: pointer;
            border: none;
            transition: var(--transition);
            text-decoration: none;
        }

        .button i {
            margin-right: 8px;
        }

        .button-little {
            padding: 6px 12px;
            font-size: 13px;
        }

        .bg-green {
            background: var(--secondary-color);
            color: white;
        }

        .bg-red {
            background: var(--danger-color);
            color: white;
        }

        .bg-green:hover, .bg-red:hover {
            opacity: 0.9;
            transform: translateY(-2px);
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 20px;
        }

        .btn i {
            margin-right: 8px;
        }

        /* 优化iframe容器 */
        .iframe-container {
            flex: 1;
            overflow: hidden;
            position: relative;
        }

        .admin iframe {
            width: 100%;
            height: 100%;
            border: none;
            display: block;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 800px;
        }

        thead {
            background: #f8f9fa;
        }

        th, td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid var(--border-color);
        }

        th {
            font-weight: 600;
            color: var(--text-dark);
            font-size: 14px;
        }

        td {
            font-size: 14px;
        }

        /* 响应式设计 */
        @media (max-width: 768px) {
            .sidebar {
                width: 70px;
            }

            .sidebar .logo h1, .sidebar .menu-item span {
                display: none;
            }

            .sidebar .menu-item {
                justify-content: center;
                padding: 18px 0;
            }

            .sidebar .menu-item i {
                margin-right: 0;
                font-size: 20px;
            }

            .main-content {
                margin-left: 70px;
                padding: 15px;
            }

            .topbar {
                flex-direction: column;
                align-items: flex-start;
                gap: 15px;
            }

            .head-l {
                width: 100%;
                justify-content: space-between;
            }
        }
    </style>
</head>
<body>
<!-- 侧边导航 -->
<div class="sidebar">
    <div class="sidebar-header">
        <div class="logo">
            <i class="fas fa-store"></i>
            <h1>商家后台</h1>
        </div>
    </div>

    <div class="sidebar-menu">
        <div class="menu-item active" >
            <i class="fas fa-list"></i>
            <span><a href="${ctx}/itemCategory/tj"  target="right">销售统计</a></span>
        </div>
        <div class="menu-item" id="categoryMenu">
            <i class="fas fa-list"></i>
            <span><a href="${ctx}/itemCategory/findBySql"  target="right">类目管理</a></span>
        </div>
        <div class="menu-item" id="productMenu">
            <i class="fas fa-box-open"></i>
            <span><a href="${ctx}/item/findBySql" target="right">商品管理</a></span>
        </div>
        <div class="menu-item" id="orderMenu">
            <i class="fas fa-shopping-cart"></i>
            <span><a href="${ctx}/itemOrder/findBySql" target="right">订单管理</a></span>
        </div>
        <div class="menu-item" id="messageMenu">
            <i class="fas fa-comments"></i>
            <span><a href="${ctx}/message/findBySql" target="right">留言管理</a></span>
        </div>
    </div>
</div>

<!-- 主内容区 -->
<div class="main-content">
    <!-- 顶部导航 -->
    <div class="topbar">
        <div class="page-title">
            <div class="head-l">
                <a class="button button-little bg-green" href="${ctx}/login/uIndex" target="_blank">
                    <i class="fas fa-home"></i>前台首页
                </a>
                <a class="button button-little bg-red" href="bumtuichu.html">
                    <i class="fas fa-power-off"></i>退出登录
                </a>
            </div>
        </div>

        <div class="user-info">
            <div class="notifications">
            </div>
        </div>
    </div>

    <!-- 优化后的iframe容器 -->
    <div class="iframe-container">
        <iframe scrolling="auto" frameborder="0" src="${ctx}/itemCategory/tj" name="right" width="100%" height="100%"></iframe>
    </div>
</div>

<script>
    // 菜单项点击事件 - 只负责切换激活状态
    document.querySelectorAll('.menu-item').forEach(item => {
        item.addEventListener('click', function(e) {
            // 移除所有菜单项的active类
            document.querySelectorAll('.menu-item').forEach(menu => {
                menu.classList.remove('active');
            });

            // 给当前点击的菜单项添加active类
            this.classList.add('active');
        });
    });

    // // 初始设置
    // window.onload = function() {
    //     // 设置默认激活菜单
    //     document.getElementById('categoryMenu').classList.add('active');
    // };
</script>
</body>
</html>