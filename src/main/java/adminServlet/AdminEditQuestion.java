package adminServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/admin/edit")
public class AdminEditQuestion extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
    	HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.html");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><head><link rel=\"stylesheet\" href=\"../css/style.css\"></head><body><div class='container'>");

        try (Connection con = DBUtility.getConnection()) {

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM questions WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Edit Question</h2>");
                out.println("<form action='update' method='post'>");

                out.println("<input type='hidden' name='id' value='" + id + "'>");

                out.println("Question:<br>");
                out.println("<textarea name='question' rows='4' cols='50'>"
                        + rs.getString("question") + "</textarea><br><br>");

                out.println("A: <input name='a' value='" + rs.getString("option_a") + "'><br>");
                out.println("B: <input name='b' value='" + rs.getString("option_b") + "'><br>");
                out.println("C: <input name='c' value='" + rs.getString("option_c") + "'><br>");
                out.println("D: <input name='d' value='" + rs.getString("option_d") + "'><br><br>");

                out.println("Correct Option: ");
                out.println("<input name='correct' value='" +
                        rs.getString("correct_option") + "'><br><br>");

                out.println("<button type='submit'>Update</button>");
                out.println("</form>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

