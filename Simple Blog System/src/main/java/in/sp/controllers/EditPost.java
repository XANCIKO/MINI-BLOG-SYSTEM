package in.sp.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.sp.dbcon.DbConnection;
import in.sp.models.Post;
import in.sp.models.User;

@WebServlet("/editPost")
public class EditPost extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		
		if(session==null || session.getAttribute("session_user")==null) {
			resp.sendRedirect("/dashboard.jsp");
			return;
		}
		int postId = Integer.parseInt(req.getParameter("id"));
		try {
			User user = (User)session.getAttribute("session_user");
			int userId = user.getId();
			
			Connection con = DbConnection.getConnection();
			String sql = "SELECT * FROM POSTS WHERE id = ? AND user_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, postId);
            ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Post post = new Post();
                post.setId(rs.getInt("id"));
                post.setTitle(rs.getString("title"));
                post.setContent(rs.getString("content"));
                post.setUserId(rs.getInt("user_id"));
                post.setDate(rs.getString("created_at"));
                
                req.setAttribute("post", post);
                RequestDispatcher rd = req.getRequestDispatcher("editPost.jsp");
                rd.forward(req, resp);
            } else {
                
                resp.sendRedirect("all_post.jsp");
            }
		}
		catch (Exception e) {
			e.printStackTrace();
			resp.sendRedirect("all_post.jsp");
		}
	}

}
