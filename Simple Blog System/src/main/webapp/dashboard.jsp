<%@page import="in.sp.models.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
  body {
    margin: 0;
    padding: 20px;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background-color: #1e1e2f;
    color: #f0f0f0;
  }

  .container {
    max-width: 700px;
    margin: auto;
    background-color: #2a2a3d;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 0 12px rgba(0, 0, 0, 0.6);
  }

  h2 {
    color: #72f7ff;
    font-weight: 600;
  }

  p {
    color: #cccccc;
    font-size: 15px;
  }

  a {
    display: inline-block;
    margin: 10px 10px 0 0;
    padding: 10px 14px;
    background-color: #4c5c96;
    color: #ffffff;
    text-decoration: none;
    border-radius: 5px;
    transition: background 0.2s ease-in-out;
  }

  a:hover {
    background-color: #7289da;
  }

  hr {
    border: 1px solid #444;
    margin: 20px 0;
  }
</style>
</head>
<body>
	<%
		User user =(User)session.getAttribute("session_user");
	%>
  <div class="container">
    <h2>Welcome, <%= user.getName() %> </h2>
    <p>Email: <%= user.getEmail() %></p>
    <p>City: <%= user.getCity() %></p>
    <hr>
    <a href="add_post.jsp"> Add Post</a>
    <a href="allpost"> View Posts</a>
    <a href="logout"> Logout</a>
  </div>
</body>
</html>