package com.todolist;

import java.io.IOException;


import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ViewTasks extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
	
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		out.println("<html>");
		out.println("<body>");
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ToDoList", "root", "rootpassword");
			PreparedStatement ps = con.prepareStatement("Select * from todolist");
		
			ResultSet  rs = ps.executeQuery();
			out.println("<table border='1'>");
			out.println("<tr><th>Tasks</th><th>Status</th></tr>");
			while(rs.next()) {
				out.println("<tr>");
				out.println("<td>" + rs.getString("task") + "</td>");
				out.println("<td>"+rs.getString("status") + "</td>");
				out.println("</tr>");
			}
			out.println("</table>");
			con.close();
		}
		catch(Exception e) {
			out.println(e);
		}
		
	}
}
