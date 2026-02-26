package servlet;

import java.io.IOException;
import java.util.Map;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/question")
public class QuestionChange extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession s = req.getSession();
        int index = (int) s.getAttribute("index");
        Map<Integer, String> answers =
            (Map<Integer, String>) s.getAttribute("answers");

        String ans = req.getParameter("answer");
        if (ans != null) answers.put(index, ans);

        String action = req.getParameter("action");
        if ("next".equals(action)) index++;
        if ("prev".equals(action)) index--;

        if (index < 0) index = 0;

        s.setAttribute("index", index);

        resp.sendRedirect("test.jsp");
    }
}

