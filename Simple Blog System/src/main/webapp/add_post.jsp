<%@ page import="in.sp.models.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
	<% User user = (User)session.getAttribute("session_user");
		if(user == null){
				response.sendRedirect(".login.html");
				return;
		}
 	%>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Add Post</title>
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
      margin-bottom: 20px;
    }

    label {
      display: block;
      margin-top: 15px;
      font-weight: bold;
    }

    input[type="text"],
    textarea {
      width: 100%;
      padding: 10px;
      margin-top: 5px;
      border-radius: 6px;
      border: none;
      background-color: #3a3a4d;
      color: #ffffff;
      font-size: 14px;
    }

    textarea {
      resize: vertical;
      height: 150px;
    }

    button {
      margin-top: 20px;
      padding: 10px 16px;
      background-color: #4c5c96;
      color: #ffffff;
      border: none;
      border-radius: 5px;
      font-size: 15px;
      cursor: pointer;
    }

    button:hover {
      background-color: #7289da;
    }

    a {
      display: inline-block;
      margin-top: 20px;
      color: #72f7ff;
      text-decoration: none;
    }

    a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>
  <div class="container">
    <h2> Add a New Post</h2>

    <form action="addPost" method="post">
      <label for="title">Post Title</label>
      <input type="text" id="title" name="title" required>

      <label for="content">Post Content</label>
      <textarea id="content" name="content" required></textarea>

      <button type="submit">Publish</button>
    </form>

    <a href="dashboard.jsp"> Back to Dashboard</a>
  </div>
</body>
</html>