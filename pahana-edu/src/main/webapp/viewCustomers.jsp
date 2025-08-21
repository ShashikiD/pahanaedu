<%@ include file="/header.jsp" %>
<jsp:include page="/flash.jsp"/>
<div class="card">
  <div style="display:flex;justify-content:space-between;align-items:center;gap:12px">
    <h2 style="margin:0">Customers</h2>
    <a href="${pageContext.request.contextPath}/addCustomer.jsp" class="btn primary">Add Customer</a>
  </div>

  <c:choose>
    <c:when test="${empty customers}"><div class="table-empty">No customers found.</div></c:when>
    <c:otherwise>
      <table class="table">
        <thead>
          <tr><th>ID</th><th>Account</th><th>Name</th><th>Phone</th><th>Units</th><th>Actions</th></tr>
        </thead>
        <tbody>
          <c:forEach var="c" items="${customers}">
            <tr>
              <td>${c.customerId}</td>
              <td>${c.accountNumber}</td>
              <td>${c.fullName}</td>
              <td>${c.phoneNumber}</td>
              <td>${c.unitsConsumed}</td>
              <td class="table-actions">
                <a class="btn" href="${pageContext.request.contextPath}/customers/edit?accountNo=${c.accountNumber}">Edit</a>
                <form method="post" action="${pageContext.request.contextPath}/customers/delete" onsubmit="return confirm('Delete this customer?')">
                  <input type="hidden" name="accountNo" value="${c.accountNumber}">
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
