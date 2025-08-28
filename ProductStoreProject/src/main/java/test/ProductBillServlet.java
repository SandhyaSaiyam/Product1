package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/productbill")
public class ProductBillServlet  extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String code = req.getParameter("pcode");
		System.out.println(code);
		ProductBean pb = new ProductBillDAO().bill(code);
	  System.out.println(pb);
		int qty = Integer.parseInt(req.getParameter("qty"));
	    int pprice = pb.getPprice();
	    int total=qty*pprice;
		
	   if(pb!=null)
	   {
		   req.setAttribute("qty", qty);
		   req.setAttribute("pprice", pprice);
		   req.setAttribute("total", total);
		   
		   req.setAttribute("bill", pb);
		   req.getRequestDispatcher("ProductBillJSP.jsp").forward(req, resp);
	   }
	
	}

}
