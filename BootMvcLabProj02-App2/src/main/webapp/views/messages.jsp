<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Spring Boot MVC Lab Task 02</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h2 { color: #007bff; }
        ul { list-style-type: square; }
        li { margin: 8px 0; }
    </style>
</head>
<body>
    <h2>Announcements & Tips</h2>

    <ul>
        <c:forEach var="msg" items="${messagesList}">
            <li>${msg}</li>
        </c:forEach>
    </ul>
</body>
</html>
