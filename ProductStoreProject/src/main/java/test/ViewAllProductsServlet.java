package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewAllProductsServlet")
public class ViewAllProductsServlet  extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		List<ProductBean> l=new ViewAllProductsDAO().view();
		
		if(!l.isEmpty())
		{
			req.setAttribute("view", l);
			req.getRequestDispatcher("ViewAllJSP.jsp").forward(req, resp);
			
		}
		else
		{
			PrintWriter pw=resp.getWriter();
			pw.println("invalid....");
		}
		
		
	}

}
