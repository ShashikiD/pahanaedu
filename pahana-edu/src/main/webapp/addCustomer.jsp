<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <h2>Add Customer</h2>
  <form method="post" action="${pageContext.request.contextPath}/customers/add" class="form">
    <div class="form-row">
      <div><label>Account No</label><input type="text" name="accountNo" required /></div>
      <div><label>Name</label><input type="text" name="name" required /></div>
    </div>
    <div class="form-row">
      <div><label>Address</label><input type="text" name="address" /></div>
      <div><label>Phone</label><input type="text" name="phone" /></div>
    </div>
    <div><label>Units</label><input type="number" name="units" min="0" step="1" value="0" /></div>
    <button class="btn primary">Create</button>
    <a href="${pageContext.request.contextPath}/viewCustomers.jsp" class="btn">Cancel</a>
  </form>
</div>
<%@ include file="/footer.jsp" %>
