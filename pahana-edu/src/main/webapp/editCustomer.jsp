<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <h2>Edit Customer</h2>
  <form method="post" action="${pageContext.request.contextPath}/customers/edit" class="form">
    <input type="hidden" name="accountNo" value="${customer.accountNumber}" />
    <div class="form-row">
      <div><label>Name</label><input type="text" name="name" value="${customer.fullName}" /></div>
      <div><label>Phone</label><input type="text" name="phone" value="${customer.phoneNumber}" /></div>
    </div>
    <div class="form-row">
      <div><label>Address</label><input type="text" name="address" value="${customer.streetAddress}" /></div>
      <div><label>Units</label><input type="number" name="units" min="0" step="1" value="${customer.unitsConsumed}" /></div>
    </div>
    <button class="btn primary">Save</button>
    <a href="${pageContext.request.contextPath}/viewCustomers.jsp" class="btn">Back</a>
  </form>
</div>
<%@ include file="/footer.jsp" %>
