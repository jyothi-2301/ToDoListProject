package com.todolist;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TaskCompleted  extends HttpServlet{
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
		
		res.setContentType("Text/Html");
		PrintWriter out = res.getWriter();
		
		out.println("<html>");
		out.println("<body>");
		
		try {
			 Class.forName("com.mysql.jdbc.Driver");
			 Connection con = DriverManager.getConnection(
					 "jdbc:mysql://localhost:3306/ToDoList","root", "rootpassword"); 
			 PreparedStatement ps = con.prepareStatement("Select * from todolist");
			 ResultSet rs = ps.executeQuery();
			 
			 out.println("<table border = 1>");
			 out.println("<tr><th> Tasks </th><th> Status </th><th> Select </th></tr>");
			 while(rs.next()) {
				 out.println("<tr>");
				
				 
				 out.println("<td>" + rs.getString("task")+ "</td>");
				 out.println( "<td>"+ rs.getString("Status")+"</td>");
				// out.println("<td><a href= 'TaskCompleted2?task="+rs.getString("task")+ "&Status = Done'>Mark As Completed</a></td>");
				 out.println("<td><a href= 'TaskCompleted2?task="+rs.getString("task")+ "'>Mark As Completed</a></td>");
				 out.println("</tr>");
			 }
			 out.println("</table>");
			 con.close();
		}
		catch(Exception e){
			out.println(e);
			
		}
	}
	
}
