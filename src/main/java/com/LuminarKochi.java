package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//servlet class
public class LuminarKochi extends HttpServlet {

	//unique ID used during serialization
	private static final long serialVersionUID = 1L;
	
	//Execute when browser send GEt request
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//read Address from servlet-specific init-param
		//This value belong only to kochu servlet
		String address=getServletConfig().getInitParameter("Address");
		
		//Read WebsiteName from context-param
		//This value belongs only to kochi servlet
		String website=getServletContext().getInitParameter("websiteName");
		
		//Tell browser that response contain HTML
		resp.setContentType("text/html");
		
		//create output stream
		PrintWriter out=resp.getWriter();
		
		//start HTML page
		out.println("<html><body>");
		
		//Display common website Name
		out.println("<center><h1>"+ website+"</h1></center>");
		
		//Display Branch Name
		out.println("<h3> Kochi Brach </h1>");
		
		//Display kochi address
		out.println("<p><b> Contact Us: </b>"+ address+"</p>");
		
		//clase HTML page
		out.println("</body></html>");
		
	}
	
	

}
