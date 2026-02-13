package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/login")
public class Login extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
    	resp.setContentType("text/html");
    	PrintWriter out = resp.getWriter();
        try {
            Connection con = DBUtility.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, req.getParameter("username"));
            ps.setString(2, req.getParameter("password"));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                HttpSession s = req.getSession();
                s.setAttribute("userId", rs.getInt("id"));
                s.setAttribute("user", rs.getString("username"));
                s.setAttribute("role", rs.getString("role"));
                resp.sendRedirect("start");
            } else {
            	RequestDispatcher dispatcher = req.getRequestDispatcher("login.html");
            	out.println("<h4>Invalid Credentials</h4>");
            	dispatcher.include(req, resp);
                
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
