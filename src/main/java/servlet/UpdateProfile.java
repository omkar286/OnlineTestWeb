package servlet;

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

import utility.DBUtility;

@WebServlet("/updateProfile")
public class UpdateProfile extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		HttpSession s = req.getSession();
		try {
			Connection con = DBUtility.getConnection();
			PreparedStatement ps = con.prepareStatement("UPDATE users SET name = ?, password = ? WHERE (id = ?);");
			ps.setString(1, req.getParameter("name"));
			ps.setString(2, req.getParameter("password"));
			ps.setInt(3, (int)s.getAttribute("userId"));

			int rowsAffected = ps.executeUpdate();
			
			RequestDispatcher dispatcher = req.getRequestDispatcher("profile");
			if (rowsAffected>0) {
				s.setAttribute("name", req.getParameter("name"));
				s.setAttribute("password", req.getParameter("password"));
				out.println("<h4>Details Updated</h4>");
//				dispatcher.include(req, resp);

			} else {
//				RequestDispatcher dispatcher = req.getRequestDispatcher("profile");
				out.println("<h4>Something went wrong</h4>");
			}
			
			dispatcher.include(req, resp);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
