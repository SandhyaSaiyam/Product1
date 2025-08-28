package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteServlet")
public class DeleteServlet  extends HttpServlet
{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	int k = new DeleteDAO().delete(req.getParameter("pcode"));
		
	if(k>0)
	{
		req.setAttribute("d", "deleted sucessfully....");
		req.getRequestDispatcher("Msg.jsp").forward(req, resp);
	}
	}

}
