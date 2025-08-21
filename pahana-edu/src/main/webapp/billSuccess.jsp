<%@ include file="/header.jsp" %>
<div class="card">
  <h2>Bill Created</h2>
  <p class="kicker">The bill has been generated and saved.</p>
  <table class="table">
    <tbody>
      <tr><th>Bill ID</th><td>${bill.billId}</td></tr>
      <tr><th>Account No</th><td>${bill.customerAccountNo}</td></tr>
      <tr><th>Customer</th><td>${customer.fullName}</td></tr>
      <tr><th>Units</th><td>${bill.units}</td></tr>
      <tr><th>Total</th><td>${bill.totalAmount}</td></tr>
      <tr><th>Created</th><td>${bill.createdAt}</td></tr>
    </tbody>
  </table>
  <div style="margin-top:12px">
    <a class="btn" href="${pageContext.request.contextPath}/billing.jsp">Back to Billing</a>
    <a class="btn success" href="${pageContext.request.contextPath}/bills.jsp">View Bills</a>
  </div>
</div>
<%@ include file="/footer.jsp" %>
