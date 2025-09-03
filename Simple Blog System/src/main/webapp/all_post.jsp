<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, in.sp.models.Post" %>
<%@ page import="in.sp.models.User" %>

<%
    User user = (User) session.getAttribute("session_user");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }

    List<Post> postList = (List<Post>)request.getAttribute("post_list"); 
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Blog Posts</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #1e2a38;
            color: #e4eefd;
            padding: 20px;
            margin: 0;
        }

        h2 {
            color: #cfdfff;
            margin-bottom: 24px;
        }

        .post-card {
            background-color: #273446;
            padding: 16px;
            margin-bottom: 20px;
            border-radius: 12px;
            box-shadow: 0 4px 12px rgba(0, 0, 50, 0.3);
            transition: transform 0.2s ease;
        }

        .post-card:hover {
            transform: scale(1.01);
        }

        .post-card h3 {
            margin-top: 0;
            color: #ffffff;
        }

        .post-card p {
            color: #ccd5e0;
        }

        .post-card small {
            color: #98a6b8;
        }

        .btn {
            padding: 6px 12px;
            margin-right: 10px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: bold;
            color: #fff;
        }

        .edit-btn {
            background-color: #4da3ff;
        }

        .delete-btn {
            background-color: #ff5c5c;
        }

        .edit-btn:hover, .delete-btn:hover {
            opacity: 0.85;
        }

        .no-posts {
            color: #bbb;
            margin-top: 20px;
        }
    </style>
</head>
<body>

    <h2>All Your Blog Posts</h2>
    
    <%
        String msg = (String) session.getAttribute("message");
        if (msg != null) {
    %>
        <p style="color: #7fffd4; font-weight: bold;"><%= msg %></p>
    <%
            session.removeAttribute("message");
        }
    %>

    <%
        if (postList != null && !postList.isEmpty()) {
            for (Post p : postList) {
    %>
        <div class="post-card">
            <h3><%= p.getTitle() %></h3>
            <p><%= p.getContent() %></p>
            <p><small>Posted on: <%= p.getDate() %></small></p>
            <form action="editPost" method="get" style="display:inline;">
                <input type="hidden" name="id" value="<%= p.getId() %>">
                <button class="btn edit-btn" type="submit">Edit</button>
            </form>
            <form action="deletePost" method="post" style="display:inline;" 
      				onsubmit="return confirm('Are you sure you want to delete this post?');">
    			<input type="hidden" name="id" value="<%= p.getId() %>">
    			<button class="btn delete-btn" type="submit">Delete</button>
		</form>

        </div>
    <%
            }
        } else {
    %>
        <div class="no-posts">You haven't created any posts yet.</div>
    <%
        }
    %>

</body>
</html>
