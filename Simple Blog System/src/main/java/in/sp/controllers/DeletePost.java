package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.sp.dbcon.DbConnection;
import in.sp.models.User;

@WebServlet("/deletePost")
public class DeletePost extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		HttpSession session = req.getSession(false);
		
		
		if(session == null || session.getAttribute("session_user")==null) {
			resp.sendRedirect("/login.html");
			return;
		}
		
		User user = (User)session.getAttribute("session_user");
		
		String StrPostId= req.getParameter("id");
		try {
			
			int postId = Integer.parseInt(StrPostId);
			int userId = user.getId();
			Connection con = DbConnection.getConnection();
			String sql_del_query = "DELETE FROM POSTS WHERE id=? AND user_id = ?";
			PreparedStatement ps = con.prepareStatement(sql_del_query);
			ps.setInt(1,postId);
			ps.setInt(2, userId);
			
			int isDeleted = ps.executeUpdate();				
			resp.sendRedirect("dashboard.jsp");            
           
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
