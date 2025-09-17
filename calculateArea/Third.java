package Servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/third")
public class Thrid extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO Auto-generated method stub
        System.out.println("Do Get Request by third servlet");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // TODO Auto-generated method stub
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String gender = "";
        if (req.getParameter("gender").equals("male")) {
            gender = "male";
        } else {
            gender = "Female";
        }

        System.out.println("Form Submitted");
        System.out.println("Username : " + username);
        System.out.println("Password : " + password);
        System.out.println("Gender :" + gender);

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();
        writer.print("<h1>Form Submmited</h1>");
        Date date = new Date(2024, 08, 15);
        writer.print("""

				<h2>Username : %s</h2>
				<h2>Gender : %s</h2>
				<h3>Date : %s</h3>
				""".formatted(username, gender, date));

    }

}
