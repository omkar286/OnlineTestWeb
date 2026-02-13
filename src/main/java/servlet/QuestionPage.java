package servlet;

import java.io.*;
import java.sql.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/test")
public class QuestionPage extends HttpServlet {
	
	private static final int TOTAL_TIME = 25 * 60;
	
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		HttpSession session = req.getSession(false);
		if (session == null || session.getAttribute("index") == null) {
			resp.sendRedirect("login.html");
			return;
		}

		int index = (int) session.getAttribute("index");
		long startTime = (long) session.getAttribute("startTime");

        // ⏱ calculate remaining time
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        long remaining = TOTAL_TIME - elapsed;

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.println("<html><body>");
		out.println("<h3 id=\"timer\"></h3>");

		try (Connection con = DBUtility.getConnection()) {

			PreparedStatement ps = con.prepareStatement("SELECT * FROM questions LIMIT 1 OFFSET ?");
			ps.setInt(1, index);

			ResultSet rs = ps.executeQuery();

			if (!rs.next()) {
				resp.sendRedirect("submit");
				return;
			}

			out.println("<h3>Question " + (index + 1) + "</h3>");
			out.println("<form action='question' method='post'>");

			out.println("<p>" + rs.getString("question") + "</p>");

			out.println("<input type='radio' name='answer' value='A'> " + rs.getString("option_a") + "<br>");
			out.println("<input type='radio' name='answer' value='B'> " + rs.getString("option_b") + "<br>");
			out.println("<input type='radio' name='answer' value='C'> " + rs.getString("option_c") + "<br>");
			out.println("<input type='radio' name='answer' value='D'> " + rs.getString("option_d") + "<br><br>");

			out.println("<button name='action' value='prev'>Previous</button>");
			out.println("<button name='action' value='next'>Next</button>");

			out.println("</form>");

			// ⏱ TIMER (25 minutes auto-submit)
			out.println("<script>"
					 +"let time = "+remaining+";"
					+"setInterval(()=>{"
					 +"let m=Math.floor(time/60), s=time%60;"
					 +"document.getElementById('timer').innerText=m+':'+s;"
					 +"if(time--<=0) location.href='submit';"
					+"},1000);"
					  +"</script>");

//			out.println("""
//					    <script>
//					    let time = 25 * 60;
//					    setInterval(() => {
//					        let m = Math.floor(time / 60);
//					        let s = time % 60;
//					        document.title = m + ":" + (s < 10 ? "0" + s : s);
//					        if (time-- <= 0) location.href = 'submit';
//					    }, 1000);
//					    </script>
//					""");
			out.println("</body></html>");

		} catch (Exception e) {
			e.printStackTrace(out);
		}
	}
}
