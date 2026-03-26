package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/result")
public class Result extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {

		int result = Integer.parseInt(req.getParameter("res"));
		
		resp.setContentType("text/html"); 

		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		out.println("<h1>Calculater</h1> "
				+ "<a href=\"add.html\">Add</a>"
				+ "<a href=\"sub.html\">sub</a>\r\n"
				+ "	<a href=\"mul.html\">mul</a>\r\n"
				+ "	<a href=\"div.html\">div</a>");
		
//		out.println("<h3>Addition Result: " + result + "</h3>");
		
		String type=req.getParameter("type");
		switch(type) {
		case "addition":
			out.println("<h3>Addition Result: " + result + "</h3>");
			break;
		case "subtraction":
			out.println("<h3>Subtraction Result: " + result + "</h3>");
			break;

		case "multiplication":
			out.println("<h3>Multiplication Result: " + result + "</h3>");
			break;

		case "division":
			out.println("<h3>Division Result: " + result + "</h3>");
			break;
		}

		
		
		out.println("</body>");
		out.println("</html>");
	}
}

