package servlet;

import java.io.IOException;
import java.util.HashMap;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/start")
public class StartTest extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession s = req.getSession();
        s.setAttribute("index", 0);
        s.setAttribute("answers", new HashMap<Integer,String>());
        s.setAttribute("startTime", System.currentTimeMillis());
        resp.sendRedirect("test.jsp");
    }
}
