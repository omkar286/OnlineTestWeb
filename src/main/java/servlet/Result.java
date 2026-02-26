package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/result")
public class Result extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession s= req.getSession(false);
		PrintWriter out = resp.getWriter();
		out.println("<h2>Test Finished</h2>"
				+ "<p>Your result has been saved.</p>"
				+ "<br>"
				+ "<a href=\"profile\">Profile</a>");
		

	}
}
