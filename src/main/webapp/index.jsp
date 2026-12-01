<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
</head>
<body>
<h1>Shopping</h1>

<c:if test="${not empty fullName}">
    <p>Welcome back, <c:out value="${fullName}"/>!</p>
</c:if>

<h2>List of albums</h2>

<table>
    <tr>
        <th>Album</th>
        <th>Price</th>
        <th>Download</th>
        <th>Cart</th>
    </tr>
    <c:forEach var="p" items="${products}">
        <tr>
            <td><c:out value="${p.description}"/></td>
            <td>${p.priceCurrencyFormat}</td>
            <td>
                <a href="<c:url value='/download?action=checkUser&amp;productCode=${p.code}'/>">
                    Download
                </a>
            </td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="${p.code}">
                    <input type="submit" value="Add To Cart">
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

<p><a href="cart.jsp">View Cart</a></p>

<p>
    <a href="download?action=viewCookies">View all cookies</a> |
    <a href="download?action=deleteCookies">Delete cookies</a>
</p>

<p><a href="download?action=register">Email Register</a></p>
</body>
</html>