<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Download Registration</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
<h1>Download registration</h1>
<p>To register for our downloads, enter your name and email address below. Then, click on the Submit button.</p>

<form action="download" method="post">
    <input type="hidden" name="action" value="registerUser">

    <label>Email:</label><br>
    <input type="email" name="email" value="<c:out value='${user.email}'/>" required><br><br>

    <label>First Name:</label><br>
    <input type="text" name="firstName" value="<c:out value='${user.firstName}'/>" required><br><br>

    <label>Last Name:</label><br>
    <input type="text" name="lastName" value="<c:out value='${user.lastName}'/>" required><br><br>

    <input type="submit" value="Register">
</form>
</body>
</html>