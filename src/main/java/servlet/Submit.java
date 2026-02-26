package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import utility.DBUtility;

@WebServlet("/submit")
public class Submit extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
    	
    	resp.setContentType("text/html");
    	PrintWriter out = resp.getWriter();

    	HttpSession s = req.getSession(false);
		if (s == null || s.getAttribute("index") == null) {
			resp.sendRedirect("login.html");
			return;
		}
		
        Map<Integer,String> ans =
            (Map<Integer,String>)s.getAttribute("answers");
        String name = (String) s.getAttribute("name");
		String username = (String) s.getAttribute("username");

        int score = 0;
        int questionCount=0;
        try {
            Connection con = DBUtility.getConnection();
            ResultSet rs = con.prepareStatement(
                "SELECT id,correct_option,count(*) OVER() as total_count FROM questions").executeQuery();
            int i=0;
            while(rs.next()) {
                if(rs.getString("correct_option").equals(ans.get(i))) score++;
                i++;
                questionCount=rs.getInt("total_count");
            }
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO results(user_id,score,total) VALUES(?,?,?)");
            ps.setInt(1,(int)s.getAttribute("userId"));
            ps.setInt(2,score);
            ps.setInt(3, questionCount);
            ps.executeUpdate();
        } catch(Exception e){e.printStackTrace();}

        RequestDispatcher dispatcher = req.getRequestDispatcher("result");
        out.println("<html><head><link rel=\"stylesheet\" href=\"css/style.css\"></head><body><div class='container'>");
        out.println("<h3>Name : " + name + "</h3>"
        		+ "<h3>Username : " + username + "</h3>");
        out.println("<h4>Score : "+score+"</h4>");
        try {
			dispatcher.include(req, resp);
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}

