package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/buyservlet")
public class BuyProductServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	 ProductBean  pb = new BuyProductDAO().buy(req.getParameter("pcode"));
	    
	    
		resp.getWriter().println("Buy Product Servlet");
		if(pb!=null)
		{
			
			req.setAttribute("pbuy", pb);
			req.getRequestDispatcher("BuyProductJSP.jsp").forward(req, resp);
		}
	}
}
