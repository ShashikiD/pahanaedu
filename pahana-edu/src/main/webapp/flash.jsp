<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:if test="${not empty error}"><div class="alert error">${error}</div></c:if>
<c:if test="${param.created == '1'}"><div class="alert success">Created successfully.</div></c:if>
<c:if test="${param.updated == '1'}"><div class="alert success">Updated successfully.</div></c:if>
<c:if test="${param.deleted == '1'}"><div class="alert success">Deleted successfully.</div></c:if>
<c:if test="${param.notfound == '1'}"><div class="alert error">Record not found.</div></c:if>
<c:if test="${param.badid == '1'}"><div class="alert error">Invalid identifier.</div></c:if>
