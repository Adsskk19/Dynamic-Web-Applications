package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/signup")
public class TestServlet extends HttpServlet {
       
  
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		//req.setAttribute("user",username);
		//req.setAttribute("pass",password);
		//Application | server scope
		ServletContext servletContext = req.getServletContext();
		servletContext.setAttribute("user",username);
		
		
		//Session Scope
		HttpSession session = req.getSession();
		session.setAttribute("pass",password);
		
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("result.jsp");
		requestDispatcher.forward(req, resp);
		
		
		
	}

}
