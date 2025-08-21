<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card"><h2>Edit Item</h2>
  <form method="post" action="${pageContext.request.contextPath}/items/edit" class="form">
    <input type="hidden" name="id" value="${item.id}" />
    <div class="form-row">
      <div><label>Name</label><input type="text" name="name" value="${item.label}" /></div>
      <div><label>Price</label><input type="number" step="0.01" min="0" name="price" value="${item.unitPrice}" /></div>
    </div>
    <div><label>Quantity</label><input type="number" min="0" step="1" name="quantity" value="${item.stockQty}" /></div>
    <button class="btn primary">Save</button>
    <a href="${pageContext.request.contextPath}/items.jsp" class="btn">Back</a>
  </form>
</div>
<%@ include file="/footer.jsp" %>
