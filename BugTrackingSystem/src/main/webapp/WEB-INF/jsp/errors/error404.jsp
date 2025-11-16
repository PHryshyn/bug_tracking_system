<%--
  Created by IntelliJ IDEA.
  User: pavelhryshyn
  Date: 13.11.25
  Time: 22:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<html>
<head>
    <meta charset="utf-8">
    <title></title>

    <link rel="stylesheet" href="<c:url value='/bootstrap/css/bootstrap.css' />" />
    <script src="<c:url value='/bootstrap/js/bootstrap.js' />"></script>
</head>
<body>
<div class="container">
    <div class="ui-state-error">
        <p class="fw-bold text-start">Error 404</p>
    </div>
    <div class="alert-warning">
        <p class="ui-state-error-text">Page not found</p>
    </div>
</div>
</body>
</html>
