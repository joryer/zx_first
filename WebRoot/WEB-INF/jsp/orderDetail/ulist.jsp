<%@page language="java" contentType="text/html; character=UTF-8" pageEncoding="UTF-8" %>
<%@include file="/common/taglibs.jsp"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%--    查看购买商品更里面的类目--%>
    <title>管理员后台</title>
    <link rel="stylesheet" href="${ctx}/resource/css/pintuer.css">
    <link rel="stylesheet" href="${ctx}/resource/css/admin.css">
    <script src="${ctx}/resource/js/jquery.js"></script>
    <script src="${ctx}/resource/js/pintuer.js"></script>
</head>
<body>
<div class="panel admin-panel">
    <table class="table table-hover text-center">
        <tr>
            <th>商品名称</th>
            <th>商品主图</th>
            <th>商品单价</th>
            <th>购买数量</th>
            <th>小计</th>
            <th>状态</th>
        </tr>
    <c:forEach items="${pagers.datas}" var="data" varStatus="l">
        <tr>
            <td>${data.item.name}</td>
            <td><img src="${data.item.url1}" alt="" style="width: 100px;height: 100px;"></td>
            <td>${data.item.price}</td>
            <td>${data.num}</td>
            <td>${data.total}</td>
            <td style="color: red">
                <c:if test="${data.status == 0}">
                        未退货
                </c:if>
                <c:if test="${data.status == 1}">
                    已退货
                </c:if>
            </td>

        </tr>
    </c:forEach>
        <tr>
            <td colspan="8">
                <div class="pagelist">
                    <!--分页开始-->
                    <pg:pager url="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&" maxIndexPages="5" items="${pagers.total}" maxPageItems="15" export="curPage=pageNumber">
                        <pg:last>
                            共${pagers.total}记录，共${pageNumber}页，
                        </pg:last>
                        当前第${curPage}页
                        <pg:first>
                            <a href="${pageUrl}">首页</a>
                        </pg:first>
                        <pg:prev>
                            <a href="${pageUrl}">上一页</a>
                        </pg:prev>
                        <pg:pages>
                            <c:choose>
                                <c:when test="${curPage eq pageNumber}">
                                    <font color="red">[${pageNumber}]</font>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageUrl}">${pageNumber}</a>
                                </c:otherwise>
                            </c:choose>
                        </pg:pages>
                        <pg:next>
                            <a href="${pageUrl}">下一页</a>
                        </pg:next>
                        <pg:last>
                            <c:choose>
                                <c:when test="${curPage eq pageNumber}">
                                    <font color="red">尾页</font>
                                </c:when>
                                <c:otherwise>
                                    <a href="${pageUrl}">尾页</a>
                                </c:otherwise>
                            </c:choose>
                        </pg:last>
                    </pg:pager>
                </div>
<%--    <div class="pagelist">--%>
<%--        共${pagers.total}记录，当前第${curPage}页/共${pageNumber}页--%>
<%--        <a href="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&page=1">首页</a>--%>
<%--        <a href="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&page=${curPage-1}" <c:if test="${curPage == 1}">style="pointer-events:none;color:#ccc;"</c:if>>上一页</a>--%>
<%--        <c:forEach begin="1" end="${pageNumber}" var="i">--%>
<%--            <c:choose>--%>
<%--                <c:when test="${i == curPage}">--%>
<%--                    <font color="red">[${i}]</font>--%>
<%--                </c:when>--%>
<%--                <c:otherwise>--%>
<%--                    <a href="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&page=${i}">${i}</a>--%>
<%--                </c:otherwise>--%>
<%--            </c:choose>--%>
<%--        </c:forEach>--%>
<%--        <a href="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&page=${curPage+1}" <c:if test="${curPage == pageNumber}">style="pointer-events:none;color:#ccc;"</c:if>>下一页</a>--%>
<%--        <a href="${ctx}/orderDetail/ulist?orderId=${obj.orderId}&page=${pageNumber}">尾页</a>--%>
<%--    </div>--%>
            </td>
        </tr>
    </table>
</div>
</body>
</html>