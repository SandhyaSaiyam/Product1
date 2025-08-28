package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")
public class UpdateServlet  extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String code=req.getParameter("code");
		String pprice=req.getParameter("pp");
		int pstock = Integer.parseInt(req.getParameter("pq"));
		
		int k = new UpdateDAO().update(code,pprice,pstock);
		
		if(k>0)
		{
			req.setAttribute("msg", "updated sucessfully...");
			req.getRequestDispatcher("Msg.jsp").forward(req, resp);
		}
		
		
	}

}
