<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Index</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <h1>Welcome to Servlet/JSP Learning</h1>
    <p>Click the link below to run your first servlet:</p>
    <a href="${pageContext.request.contextPath}/hello">Say Hello!</a>
</body>
</html>
