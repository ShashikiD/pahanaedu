<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1.0">
  <title>Login - Pahana Billing</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body class="login-wrap">
  <div class="card login-card">
    <h2>Sign in</h2>
    <p class="kicker">Use your credentials to access the dashboard.</p>
    <jsp:include page="/flash.jsp"/>
    <form method="post" action="${pageContext.request.contextPath}/login" class="form">
      <div><label>Username</label><input type="text" name="username" required /></div>
      <div><label>Password</label><input type="password" name="password" required /></div>
      <button class="btn primary" type="submit">Login</button>
    </form>
  </div>
</body>
</html>
