package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/previousResults")
public class PreviousResult extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || !"student".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.html");
            return;
        }

        int userId = (int) session.getAttribute("userId");

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body><div class='container'>");
        out.println("<h2>Your Previous Results</h2>");
        out.println("<table border='1' cellpadding='8'>");
        out.println("<tr><th>Score</th><th>Total</th><th>Date</th></tr>");

        try (Connection con = DBUtility.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "SELECT score, total, test_date FROM results WHERE user_id=? ORDER BY test_date DESC");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("score") + "</td>");
                out.println("<td>" + rs.getInt("total") + "</td>");
                out.println("<td>" + rs.getTimestamp("test_date") + "</td>");
                out.println("</tr>");
            }

            if (!found) {
                out.println("<tr><td colspan='3'>No test attempts found</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</table>");
        out.println("<br><a href='profile'>Back to Profile</a>");
        out.println("</body></html>");
    }
}

