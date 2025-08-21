<%@ include file="/header.jsp" %>
<div class="card">
  <h2>Bills</h2>
  <c:choose>
    <c:when test="${empty bills}"><div class="table-empty">No bills yet.</div></c:when>
    <c:otherwise>
      <table class="table">
        <thead><tr><th>Bill ID</th><th>Account</th><th>Units</th><th>Total</th><th>Created</th></tr></thead>
        <tbody>
          <c:forEach var="b" items="${bills}">
            <tr>
              <td>${b.billId}</td><td>${b.customerAccountNo}</td><td>${b.units}</td><td>${b.totalAmount}</td><td>${b.createdAt}</td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:otherwise>
  </c:choose>
</div>
<%@ include file="/footer.jsp" %>
