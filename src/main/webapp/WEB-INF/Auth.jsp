<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="LoginServlet" method="post">
	<input type="text" placeholder="Please enter your Email Address." name="email">
	
	<input type="text" placeholder="Please enter OTP." name="OTP">
	<br>
	<button type="submit">Login Now</button>
</form>

</body>
</html>