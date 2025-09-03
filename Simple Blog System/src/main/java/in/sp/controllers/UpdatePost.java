package in.sp.controllers;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.sp.dbcon.DbConnection;

@WebServlet("/updatePost")
public class UpdatePost extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			
		HttpSession session = req.getSession(false);
		if(session == null||session.getAttribute("session_user")==null) {
			resp.sendRedirect("/login.html");
			return;
		}	
		
		try {
            int id = Integer.parseInt(req.getParameter("id"));
            String title = req.getParameter("title");
            String content = req.getParameter("content");

            Connection con = DbConnection.getConnection();
            String query = "UPDATE posts SET title = ?, content = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, title);
            ps.setString(2, content);
            ps.setInt(3, id);

            int count = ps.executeUpdate();

            if (count > 0) {
                session.setAttribute("msg", "Post updated successfully.");
            } else {
                session.setAttribute("msg", "Failed to update post.");
            }
            
            resp.sendRedirect("allpost");

        } catch (Exception e) {
            e.printStackTrace();
            
        }
		
	
	}
	

}
