package adminServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import utility.DBUtility;

@WebServlet("/admin/questions")
public class AdminListQuestions extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<h2>Admin – Manage Questions</h2>");
        out.println("<a href='../admin.html'>Add New Question</a><br><br>");
        out.println("<table border='1' cellpadding='5'>");
        out.println("<tr><th>ID</th><th>Question</th><th>Actions</th></tr>");

        try (Connection con = DBUtility.getConnection()) {

            ResultSet rs = con.prepareStatement(
                "SELECT id, question FROM questions").executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");

                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("question") + "</td>");
                out.println("<td>");
                out.println("<a href='edit?id=" + id + "'>Edit</a> | ");
                out.println("<a href='delete?id=" + id + "'>Delete</a>");
                out.println("</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</table>");
    }
}

