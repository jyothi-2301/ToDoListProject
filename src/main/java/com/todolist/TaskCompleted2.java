package com.todolist;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TaskCompleted2 extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
		res.setContentType("text/Html");
		PrintWriter out = res.getWriter();
		
		out.println("<html>");
		out.println("<body>");
		try {
			
			String task = req.getParameter("task");
			//String status = req.getParameter("Status");
			
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ToDoList", "root", "rootpassword");
			PreparedStatement ps = con.prepareStatement("UPDATE ToDoList SET Status = 'Done' WHERE task = ? ");
			//ps.setString(1, status);
			ps.setString(1, task);
			int resultSet= ps.executeUpdate();
			if(resultSet > 0) {
				res.sendRedirect("index.html");
			}else {
				out.println("task not found");
			}			
			con.close();
			
			
		}
		catch(Exception e) {
			out.println(e);
		}
	}
	
	
	
	}



