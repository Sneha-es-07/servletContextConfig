package com;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LuminarCalicut extends HttpServlet {

	
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//read Address from servlet-specific init-param
				//This value belong only to kochi servlet
				String address=getServletConfig().getInitParameter("Address");
				
				//Read WebsiteName from context-param
				//This value belongs only to kochi servlet
				String website=getServletContext().getInitParameter("websiteName");
				
				//set response content type as HTML
				resp.setContentType("text/html");
				
				//create output stream
				PrintWriter out=resp.getWriter();
				
				//start HTML page
				out.println("<html><body>");
				
				//Display common website Name
				out.println("<center><h1>"+ website+"</h1></center>");
				
				//Display Branch Name
				out.println("<h3> Calicut Brach </h1>");
				
				//Display kochi address
				out.println("<p><b> Contact Us: </b>"+ address+"</p>");
				
				//clase HTML page
				out.println("</body></html>");
	}
	
	

}
