package in.sp.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.sp.dbcon.DbConnection;
import in.sp.models.Post;

@WebServlet("/allpost")
public class AllPost extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession(false);
		if(session == null || session.getAttribute("session_user")==null) {
			resp.sendRedirect("login.html");
			return;
		}
		List<Post> postList = new ArrayList<>();
		try {
			Connection con = DbConnection.getConnection();	
			String query  ="SELECT * FROM POSTS ORDER BY created_at DESC";
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Post post = new Post();
				post.setId(rs.getInt("id"));
				post.setContent(rs.getString("content"));
				post.setTitle(rs.getString("title"));
				post.setUserId(rs.getInt("user_id"));
				post.setDate(rs.getString("created_at"));
				postList.add(post);			
			}
			req.setAttribute("post_list",postList);
			RequestDispatcher rd = req.getRequestDispatcher("all_post.jsp");
			rd.forward(req, resp);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
