<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <h2>Add Cashier</h2>
  <form action="${pageContext.request.contextPath}/cashiers/add" method="post" class="form">
    <div class="form-row">
      <div><label>Username</label><input name="username" type="text" required></div>
      <div><label>Password</label><input name="password" type="password" required></div>
    </div>
    <button class="btn success">Create</button>
    <a class="btn" href="<c:url value='/admin'/>">Back</a>

  </form>
</div>
<%@ include file="/footer.jsp" %>
