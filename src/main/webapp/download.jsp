<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Downloads</title>
    <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    <script>
        function fakeDownload(songName) {
            const status = document.getElementById("downloadStatus");
            status.style.color = "#b34b2b";
            status.innerHTML = "Đang tải bài <strong>" + songName + "</strong>, đợi chút...";

            setTimeout(function () {
                status.style.color = "green";
                status.innerHTML = "Đã tải xong <strong>" + songName + "</strong> rồi!";
            }, 1500);
        }
    </script>
</head>
<body>
<h1>Downloads</h1>
<h2><c:out value="${product.description}"/></h2>
<p>Hello <c:out value="${user.fullName}"/>!</p>

<p id="downloadStatus"></p>

<table>
    <tr>
        <th>Song title</th>
        <th>Audio Format</th>
    </tr>
    <c:choose>
        <c:when test="${product.code == '8601'}">
            <tr>
                <td>You Are a Star</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('You Are a Star.mp3')">MP3</a></td>
            </tr>
            <tr>
                <td>Don't Make No Difference</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('Don\'t Make No Difference.mp3')">MP3</a></td>
            </tr>
        </c:when>

        <c:when test="${product.code == 'pf01'}">
            <tr>
                <td>64 Corvair</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('64 Corvair.mp3')">MP3</a></td>
            </tr>
            <tr>
                <td>Whiskey Before Breakfast</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('Whiskey Before Breakfast.mp3')">MP3</a></td>
            </tr>
        </c:when>

        <c:when test="${product.code == 'pf02'}">
            <tr>
                <td>Neon Lights</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('Neon Lights.mp3')">MP3</a></td>
            </tr>
            <tr>
                <td>Tank Hill</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('Tank Hill.mp3')">MP3</a></td>
            </tr>
        </c:when>

        <c:when test="${product.code == 'jr01'}">
            <tr>
                <td>Filter</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('Filter.mp3')">MP3</a></td>
            </tr>
            <tr>
                <td>So Long Lazy Ray</td>
                <td><a href="javascript:void(0)" onclick="fakeDownload('So Long Lazy Ray.mp3')">MP3</a></td>
            </tr>
        </c:when>
    </c:choose>
</table>

<p><a href="?action=viewAlbums">View list of albums</a></p>
<p><a href="?action=viewCookies">View all cookies</a></p>
</body>
</html>