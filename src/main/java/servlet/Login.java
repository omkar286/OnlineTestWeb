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

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String role = req.getParameter("role");

        try {
            Connection con = DBUtility.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=? AND role=?");

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession s = req.getSession();

                s.setAttribute("userId", rs.getInt("id"));
                s.setAttribute("name", rs.getString("name"));
                s.setAttribute("username", rs.getString("username"));
                s.setAttribute("password", rs.getString("password"));
                s.setAttribute("role", rs.getString("role"));

                resp.sendRedirect("profile");
            } else {
                RequestDispatcher dispatcher =
                        req.getRequestDispatcher("login.html");
                out.println("<h4 style='color:red'>Invalid Credentials or Role</h4>");
                dispatcher.include(req, resp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
