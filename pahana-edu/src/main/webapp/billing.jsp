<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <h2>Generate Bill</h2>
  <form method="post" action="${pageContext.request.contextPath}/billing/generate" class="form">
    <div class="form-row">
      <div><label>Account No</label><input type="text" name="accountNo" required /></div>
      <div><label>Units (optional)</label><input type="number" min="0" step="1" name="units" /></div>
    </div>
    <button class="btn primary">Generate</button>
  </form>
</div>
<%@ include file="/footer.jsp" %>

