<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title><c:out value="${pageTitle != null ? pageTitle : 'Pahana Billing'}"/></title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<div class="navbar">
  <div class="brand"><a href="${pageContext.request.contextPath}/admin">Pahana Billing</a></div>
<div class="nav-right">
  <a href="<c:url value='/admin'/>">Dashboard</a>
<a href="<c:url value='/customers'/>">Customers</a>
<a href="<c:url value='/items'/>">Items</a>
<a href="<c:url value='/billing'/>">Billing</a>
<a href="<c:url value='/bills'/>">Bills</a>
<!-- NEW: Help link (points to a simple JSP page) -->
    <a href="<c:url value='/help.jsp'/>">Help</a>

  <form action="${pageContext.request.contextPath}/logout" method="post" style="display:inline;">
    <button class="btn link" type="submit">Logout</button>
  </form>
</div>

</div>
<div class="container">
