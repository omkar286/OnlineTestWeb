<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, utility.DBUtility" %>
<%@ page session="true" %>

<%
    Integer index = (Integer) session.getAttribute("index");
    Long startTime = (Long) session.getAttribute("startTime");
    String name = (String) session.getAttribute("name");
    String username = (String) session.getAttribute("username");

    if (index == null || startTime == null) {
        response.sendRedirect("login.html");
        return;
    }

    int TOTAL_TIME = 25 * 60;

    long elapsed = (System.currentTimeMillis() - startTime) / 1000;
    long remaining = TOTAL_TIME - elapsed;

    if (remaining <= 0) {
        response.sendRedirect("submit");
        return;
    }

    String question = "";
    String a="", b="", c="", d="";

    try {
        Connection con = DBUtility.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM questions LIMIT 1 OFFSET ?");
        ps.setInt(1, index);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            question = rs.getString("question");
            a = rs.getString("option_a");
            b = rs.getString("option_b");
            c = rs.getString("option_c");
            d = rs.getString("option_d");
        } else {
            response.sendRedirect("submit");
            return;
        }

        con.close();
    } catch(Exception e){
        out.println("Error: " + e.getMessage());
    }
%>

<html>
<head>
    <title>Online Test</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

<h3>Name: <%= name %></h3>
<h3>Username: <%= username %></h3>

<h3 id="timer"></h3>

<h3>Question <%= index + 1 %></h3>

<form action="question" method="post">

<p><%= question %></p>

<input type="radio" name="answer" value="A"> <%= a %><br>
<input type="radio" name="answer" value="B"> <%= b %><br>
<input type="radio" name="answer" value="C"> <%= c %><br>
<input type="radio" name="answer" value="D"> <%= d %><br><br>

<button name="action" value="prev">Previous</button>
<button name="action" value="next">Next</button>

</form>

<br>
<a style="margin-left: 80%;" href="submit"><button>Submit Test</button></a>

<script>
let time = <%= remaining %>;

function updateTimer(){
    let m = Math.floor(time/60);
    let s = time%60;
    document.getElementById("timer").innerText =
        "Time Left: " + m + ":" + (s<10?"0"+s:s);

    if(time <= 0){
        window.location = "submit";
    }
    time--;
}

updateTimer();
setInterval(updateTimer,1000);
</script>
</div>
</body>
</html>