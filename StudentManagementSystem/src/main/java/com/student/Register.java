package com.student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Register")
public class Register extends HttpServlet {
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			int age=Integer.parseInt(request.getParameter("age"));
			String gender=request.getParameter("gender");
			String address=request.getParameter("address");
			
			Model model=new Model();
			model.setName(name);
			model.setEmail(email);
			model.setAge(age);
			model.setGender(gender);
			model.setAddress(address);
			
			int rows=model.Register();
			HttpSession session = request.getSession();
			session.setAttribute("name", name);
			if (rows>0) {
				response.sendRedirect("/StudentManagementSystem/Success.jsp");
			}
			else {
				response.sendRedirect("/StudentManagementSystem/Failure.jsp");
			}

	}

}
