<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Help - Pahana Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
  <%@ include file="header.jsp" %>

  <div class="form-page">
    <div class="form-card">
      <h1>Help</h1>
      <ol>
        <li>Login → manage <a href="<c:url value='/customers'/>">Customers</a>.</li>
        <li>Update <a href="<c:url value='/items'/>">Items</a> (name, price, qty).</li>
        <li>Create invoices in <a href="<c:url value='/billing'/>">Billing</a> → print/save.</li>
        <li>Review past invoices in <a href="<c:url value='/bills'/>">Bills</a>.</li>
      </ol>

      <h3>Quick fixes</h3>
      <ul>
        <li>Form won’t save → fill required fields, use valid numbers.</li>
        <li>No items in Billing → add items first in <em>Items</em>.</li>
        <li>Totals wrong → check quantities/prices, then refresh.</li>
      </ul>

      <p class="kicker">Need help? Contact your system administrator.</p>
    </div>
  </div>

  <%@ include file="footer.jsp" %>
</body>
</html>
