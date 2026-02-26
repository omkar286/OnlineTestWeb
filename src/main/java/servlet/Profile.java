package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/profile")
public class Profile extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("role") == null) {
            resp.sendRedirect("login.html");
            return;
        }

        int id = (int) s.getAttribute("userId");
        String name = (String) s.getAttribute("name");
        String username = (String) s.getAttribute("username");
        String password = (String) s.getAttribute("password");
        String role = (String) s.getAttribute("role");

        out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body><div class='container'>");
        out.println("<h2>Profile</h2>");
        out.println("<h3>Welcome, " + role.toUpperCase() + "</h3>");

        // Profile update form (common for all)
        out.println("<form method='post' action='updateProfile'>");
        out.println("<p><b>ID:</b> " + id + "</p>");
        out.println("<p><b>Username:</b> " + username + "</p>");
        out.println("Name: <input type='text' name='name' value='" + name + "'><br><br>");
        out.println("Password: <input type='password' name='password' value='" + password + "'><br><br>");
        out.println("<button type='submit'>Update Details</button>");
        out.println("</form><br><hr>");

        if ("admin".equalsIgnoreCase(role)) {

            out.println("<br><h3>Admin Options</h3>");
            out.println("<ul>");
            out.println("<li><a href='admin.html'>Add Question</a></li>");
            out.println("<li><a href='admin/questions'>Manage Questions</a></li>");
            out.println("<li><a href='admin/viewStudents'>View Student Details</a></li>");
            out.println("</ul>");

        } else if ("student".equalsIgnoreCase(role)) {

            out.println("<br><h3>Student Options</h3>");
            out.println("<ul>");
            out.println("<li><a href='start'>Start Test</a></li>");
            out.println("<li><a href='previousResults'>View Previous Results</a></li>");
            out.println("</ul>");
        }

        out.println("<br><a href='logout'>Logout</a>");
        out.println("</div></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
