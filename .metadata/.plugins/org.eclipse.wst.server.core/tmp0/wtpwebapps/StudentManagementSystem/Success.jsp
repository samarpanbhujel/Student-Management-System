
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Success</title>
<style>
    body {
        font-family: Arial;
        text-align: center;
        margin-top: 100px;
        background: #f0fff4;
    }
    h1 { color: green; }
</style>
</head>
<body>

    <h1>Registration Successful!</h1>
    <% String name =(String)session.getAttribute("name"); %>>
    <p><%= name %>>, Your data has been submitted successfully.</p>

    <a href="index.html">Go Back</a>

</body>
</html>
