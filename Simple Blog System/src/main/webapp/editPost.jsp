<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="in.sp.models.Post" %>
<%
    Post post = (Post) request.getAttribute("post");
    if (post == null) {
        out.println("<h3 style='color:red;'>Post not found.</h3>");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Post</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #1e2a38;
            color: #e4eefd;
            padding: 40px;
        }

        h2 {
            color: #cfdfff;
            margin-bottom: 24px;
        }

        form {
            background-color: #273446;
            padding: 24px;
            border-radius: 12px;
            max-width: 600px;
            margin: auto;
        }

        label {
            display: block;
            margin-top: 12px;
            margin-bottom: 6px;
            color: #ccd5e0;
        }

        input[type="text"],
        textarea {
            width: 100%;
            padding: 10px;
            border-radius: 6px;
            border: none;
            background-color: #1c2533;
            color: #fff;
        }

        input[type="submit"] {
            margin-top: 20px;
            padding: 10px 20px;
            border: none;
            border-radius: 6px;
            background-color: #4da3ff;
            color: #fff;
            font-weight: bold;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #378fe3;
        }
    </style>
</head>
<body>

    <h2>Edit Your Post</h2>

    <form action="updatePost" method="post">
        <input type="hidden" name="id" value="<%= post.getId() %>">

        <label for="title">Title:</label>
        <input type="text" id="title" name="title" value="<%= post.getTitle() %>" required>

        <label for="content">Content:</label>
        <textarea id="content" name="content" rows="8" required><%= post.getContent() %></textarea>

        <input type="submit" value="Update Post">
    </form>

</body>
</html>
