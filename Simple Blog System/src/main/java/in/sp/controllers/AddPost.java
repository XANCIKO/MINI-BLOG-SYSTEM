package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.sp.dbcon.DbConnection;
import in.sp.models.User;

@WebServlet("/addPost")
public class AddPost extends HttpServlet{
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		String title = req.getParameter("title");
		String content= req.getParameter("content");
		
		HttpSession session = req.getSession(false);
		User user = (User)session.getAttribute("session_user");
		
		if(user==null) {
			resp.sendRedirect("login.html");
			return;
		}
		
		try {
			
			Connection con = DbConnection.getConnection();
			String insert_sql_query = "INSERT INTO POSTS(title,content,user_id) VALUES(?,?,?)";
			PreparedStatement ps = con.prepareStatement(insert_sql_query);
			ps.setString(1,title);
			ps.setString(2,content);
			ps.setInt(3,user.getId());
			int count = ps.executeUpdate();
			if(count > 0) {
				out.println("<h3 style = 'color:green'>Successfully Posted !! </h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/dashboard.jsp");
				rd.forward(req, resp);
				
			}
			else {
				out.println("<h3 style = 'color:red'>Couldn't Post !! </h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/dashboard.jsp");
				rd.forward(req, resp);
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
			out.println("<h3 style = 'color:red'>Server Error !! </h3>");
			RequestDispatcher rd = req.getRequestDispatcher("/dashboard.jsp");
			rd.forward(req, resp);
		}
		
	}
}
