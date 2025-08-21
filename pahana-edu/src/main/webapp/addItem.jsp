<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card"><h2>Add Item</h2>
  <form method="post" action="${pageContext.request.contextPath}/items/add" class="form">
    <div class="form-row">
      <div><label>Name</label><input type="text" name="name" required /></div>
      <div><label>Price</label><input type="number" name="price" min="0" step="0.01" required /></div>
    </div>
    <div><label>Quantity</label><input type="number" name="quantity" min="0" step="1" required /></div>
    <button class="btn primary">Create</button>
    <a href="${pageContext.request.contextPath}/items.jsp" class="btn">Cancel</a>
  </form>
</div>
<%@ include file="/footer.jsp" %>
