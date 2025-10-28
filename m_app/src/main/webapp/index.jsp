<%@ page import="com.employ.beantest.MessageHelper" %>

<html>
<head>
    <title>Simple JSP Example</title>
</head>
<body>
<h2>JSP calling a Java class method</h2>
<p>Message from Java class: <%= MessageHelper.getMessage() %></p>
</body>
</html>
