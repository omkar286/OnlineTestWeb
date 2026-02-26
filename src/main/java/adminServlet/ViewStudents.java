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

@WebServlet("/admin/viewStudents")
public class ViewStudents extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		HttpSession session = req.getSession(false);
		if (session == null || !"admin".equals(session.getAttribute("role"))) {
			resp.sendRedirect("login.html");
			return;
		}

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		out.println("<html><head><link rel=\"stylesheet\" href=\"../css/style.css\"></head><body><div class='container'>");
		out.println("<h2>Student Details</h2>");

		out.println("<table border='1' cellpadding='8'>");
		out.println("<tr>");
		out.println("<th>ID</th>");
		out.println("<th>Name</th>");
		out.println("<th>Username</th>");
		out.println("<th>Role</th>");
		out.println("<th>Results</th>");
		out.println("</tr>");

		try (Connection con = DBUtility.getConnection()) {

			PreparedStatement ps = con
					.prepareStatement("SELECT id, name, username, role FROM users WHERE role='student'");
			ResultSet rs = ps.executeQuery();

			boolean found = false;

			while (rs.next()) {
				found = true;
				int studentId = rs.getInt("id");

				out.println("<tr>");
				out.println("<td>" + studentId + "</td>");
				out.println("<td>" + rs.getString("name") + "</td>");
				out.println("<td>" + rs.getString("username") + "</td>");
				out.println("<td>" + rs.getString("role") + "</td>");

				// 🔥 Show Results link
				out.println("<td>");
				out.println("<a href='studentResults?studentId=" + studentId + "'>");
				out.println("View Results</a>");
				out.println("</td>");

				out.println("</tr>");
			}

			if (!found) {
				out.println("<tr><td colspan='5'>No students found</td></tr>");
			}

		} catch (Exception e) {
			e.printStackTrace(out);
		}

		out.println("</table>");
		out.println("<br><a href='../profile'>Back to Profile</a>");
		out.println("</body></html>");
	}
}
