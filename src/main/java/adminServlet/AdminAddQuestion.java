package adminServlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/addQuestion")
public class AdminAddQuestion extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
    	HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.html");
            return;
        }

        try (Connection con = DBUtility.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO questions(question, option_a, option_b, option_c, option_d, correct_option) " +
                "VALUES (?,?,?,?,?,?)");

            ps.setString(1, req.getParameter("question"));
            ps.setString(2, req.getParameter("a"));
            ps.setString(3, req.getParameter("b"));
            ps.setString(4, req.getParameter("c"));
            ps.setString(5, req.getParameter("d"));
            ps.setString(6, req.getParameter("correct"));

            ps.executeUpdate();
            resp.sendRedirect("admin/questions");

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error adding question");
        }
    }
}

