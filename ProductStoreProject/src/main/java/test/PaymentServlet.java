package test;

import java.io.IOException;

import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/payment")
public class PaymentServlet  extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String code=req.getParameter("pcode");
		String ubuy=req.getParameter("ubuy");
		
		int k=new PaymentDAO().pay(code,ubuy);
		if(k>0)
		{
			req.setAttribute("pay", "payment sucessfully completed...");
			req.getRequestDispatcher("PaymentJSP.jsp").forward(req, resp);
		}
		else {
			PrintWriter pw =resp.getWriter();
			pw.println("invalid");
		}
	}

}
