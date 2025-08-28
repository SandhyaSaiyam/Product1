package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/product")
public class ProductServlet extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		ProductBean pb=new ProductBean();
		pb.setPcode(Integer.parseInt(req.getParameter("pc")));
		pb.setPname(req.getParameter("pn"));
		pb.setPprice(Integer.parseInt(req.getParameter("pp")));
		pb.setPstock(Integer.parseInt(req.getParameter("ps")));
		
		int k= new ProductDAO().insertProduct(pb);
		
		
		if(k>0)
		{
			req.setAttribute("msg","Product Added  Successfully ..." );
			req.getRequestDispatcher("AddProductSuccess.jsp");
		}
		else
		{
			PrintWriter pw=resp.getWriter();
			pw.println("not inserted .....");
		}
	}

}
