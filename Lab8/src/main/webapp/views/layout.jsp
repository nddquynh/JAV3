<%@ page pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<fmt:setBundle basename="i18n.global" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><fmt:message key="title" /></title>
</head>
<body>
<header>
    <h1><fmt:message key="title" /></h1>
</header>

<nav>
    <hr>
    <c:url var="path" value="/home" />
    <a href="${path}/index"><fmt:message key="menu.home"/></a> |
    <a href="${path}/about"><fmt:message key="menu.about"/></a> |
    <a href="${path}/contact"><fmt:message key="menu.contact"/></a> |

    <!-- Các nút chọn ngôn ngữ -->
    <a href="?lang=vi">Tiếng Việt</a> |
    <a href="?lang=en">English</a>
    <hr>
</nav>

<main>
    <c:if test="${not empty view}">
        <jsp:include page="${view}" />
    </c:if>
</main>

<footer>
    <hr>
    <fmt:message key="footer.text" />
</footer>
</body>
</html>
