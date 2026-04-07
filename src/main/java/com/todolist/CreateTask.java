package com.todolist;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class CreateTask extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		String task = req.getParameter("task");
		
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ToDoList", "root", "rootpassword");
			PreparedStatement ps = con.prepareStatement("insert into ToDoList(task, status) values (?,?)");
			ps.setString(1, task);
			ps.setString(2, "Pending");
			
			int i = ps.executeUpdate();
			if(i>0)
				out.println("Successfully "
						+ "added a task to the list");
		}
		catch(Exception e) {
			out.println(e);
		}
		
		
		
		
		
		
		
		
		
		
		
		/*
		 * ArrayList<String> Tasks = new ArrayList<>(); String task =
		 * req.getParameter("task"); Tasks.add(task);
		 * 
		 * 
		 * HttpSession session = req.getSession(); session.setAttribute("list", Tasks);
		 * 
		 * 
		 * 
		 * res.getWriter().println("YOUR TASK IS ADDED TO THE TO-DO LIST");
		 * res.sendRedirect("ViewTasks");
		 * 
		 * System.out.println("is checked createtask file ");
		 */
		
		
	}
	
	
}
