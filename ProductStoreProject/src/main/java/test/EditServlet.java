package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/EditServlet")
public class EditServlet extends  HttpServlet
{
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		//double price=Double.parseDouble(req.getParameter("pcode"));

	ProductBean pb = new EditDAO().edit(Integer.parseInt(req.getParameter("pcode")));
	
	if(pb!=null)
	{
		req.setAttribute("pb", pb);
		req.getRequestDispatcher("EditJSP.jsp").forward(req, resp);
		
	}
	else
	{
		
	}
		
		
	}
}


