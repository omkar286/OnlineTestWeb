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

@WebServlet("/admin/update")
public class AdminUpdateQuestion extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
    	
    	HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.html");
            return;
        }


        try (Connection con = DBUtility.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "UPDATE questions SET question=?, option_a=?, option_b=?, " +
                "option_c=?, option_d=?, correct_option=? WHERE id=?");

            ps.setString(1, req.getParameter("question"));
            ps.setString(2, req.getParameter("a"));
            ps.setString(3, req.getParameter("b"));
            ps.setString(4, req.getParameter("c"));
            ps.setString(5, req.getParameter("d"));
            ps.setString(6, req.getParameter("correct"));
            ps.setInt(7, Integer.parseInt(req.getParameter("id")));

            ps.executeUpdate();
            resp.sendRedirect("questions");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

