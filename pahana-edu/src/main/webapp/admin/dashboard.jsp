<%@ include file="/header.jsp" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<h1 style="margin-top:0">Dashboard</h1>
<p class="kicker">Quick overview</p>

<div class="grid grid-2">
  <!-- Customers -->
  <div class="card">
    <h2>Customers</h2>
    <p class="kicker">Total registered customers</p>
    <div class="badge">${empty customerCount ? 0 : customerCount}</div>
    <div style="margin-top:12px"><a class="btn" href="<c:url value='/customers'/>">Manage</a></div>
  </div>

  <!-- Items -->
  <div class="card">
    <h2>Items</h2>
    <p class="kicker">Items in stock</p>
    <div class="badge">${empty itemCount ? 0 : itemCount}</div>
    <div style="margin-top:12px"><a class="btn" href="<c:url value='/items'/>">Manage</a></div>
  </div>
</div>

<hr/>

<!-- Only ADMINs see this -->
<c:if test="${sessionScope.user ne null 
             and sessionScope.user.role ne null
             and fn:toLowerCase(sessionScope.user.role) == 'admin'}">
  <div class="card">
    <h2>Cashiers</h2>
    <p class="kicker">Add a new cashier account</p>
    <form action="<c:url value='/cashiers/add'/>" method="post" class="form">
      <div class="form-row">
        <div><label>Username</label><input name="username" type="text" required></div>
        <div><label>Password</label><input name="password" type="password" required></div>
      </div>
      <button class="btn success">Add Cashier</button>
    </form>
  </div>
</c:if>

<%@ include file="/footer.jsp" %>
