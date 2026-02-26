package adminServlet;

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

@WebServlet("/admin/studentResults")
public class StudentResults extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.html");
            return;
        }

        int studentId = Integer.parseInt(req.getParameter("studentId"));

        resp.setContentType("text/html");
        
        PrintWriter out = resp.getWriter();

        
        out.println("<html><head><link rel=\"stylesheet\" href=\"../css/style.css\"></head><body><div class='container'>");
        out.println("<h2>Student Test Results</h2>");

        out.println("<table border='1' cellpadding='8'>");
        out.println("<tr><th>Score</th><th>Total</th><th>Date</th></tr>");

        try (Connection con = DBUtility.getConnection()) {

            PreparedStatement ps = con.prepareStatement(
                "SELECT score, total, test_date FROM results WHERE user_id=? ORDER BY test_date DESC");
            ps.setInt(1, studentId);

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
                out.println("<tr><td colspan='3'>No results found</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</table>");
        out.println("<br><a href='viewStudents'>Back to Students</a>");
        out.println("</body></html>");
    }
}

