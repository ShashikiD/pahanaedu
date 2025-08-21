<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <div style="display:flex;justify-content:space-between;align-items:center;gap:12px">
    <h2 style="margin:0">Items</h2>
    <a href="${pageContext.request.contextPath}/addItem.jsp" class="btn primary">Add Item</a>
  </div>

  <c:choose>
    <c:when test="${empty items}"><div class="table-empty">No items found.</div></c:when>
    <c:otherwise>
      <table class="table">
        <thead>
          <tr><th>ID</th><th>Name</th><th>Price</th><th>Qty</th><th>Actions</th></tr>
        </thead>
        <tbody>
          <c:forEach var="i" items="${items}">
            <tr>
              <td>${i.id}</td>
              <td>${i.label}</td>
              <td>${i.unitPrice}</td>
              <td>${i.stockQty}</td>
              <td class="table-actions">
                <a class="btn" href="${pageContext.request.contextPath}/items/edit?id=${i.id}">Edit</a>
                <form method="post" action="${pageContext.request.contextPath}/items/delete" onsubmit="return confirm('Delete this item?')">
                  <input type="hidden" name="id" value="${i.id}">
                  <button class="btn danger" type="submit">Delete</button>
                </form>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:otherwise>
  </c:choose>
</div>
<%@ include file="/footer.jsp" %>
