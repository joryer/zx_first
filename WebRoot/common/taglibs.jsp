<%@ taglib prefix="c" uri="/WEB-INF/tlds/c.tld" %>
<%--JSTL核心标签库，提供了最基础的JSP标签功能：条件判断，循环选择，变量操作，URL处理--%>
<%@ taglib prefix="fmt" uri="/WEB-INF/tlds/fmt.tld" %>
<%--JSTL格式化标签库：用于格式化显示，日期时间格式化，数字金额格式化，国际化信息等--%>
<%@ taglib prefix="fn" uri="/WEB-INF/tlds/fn.tld" %>
<%--JSTL函数标签库：提供字符串处理，集合操作，常用函数等--%>
<%@ taglib prefix="pg" uri="/WEB-INF/tlds/pager-taglib.tld" %>
<%--分页标签库，用于实现分页显示功能--%>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<%--当前web应用的上下文路径--%>
<script>
    var ctx = "${ctx}";
</script>