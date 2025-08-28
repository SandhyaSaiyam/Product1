package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/ViewCustProducts")
public class ViewCustProducts  extends HttpServlet
{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	
    	List<ProductBean> li=new ViewAllProductsDAO().view();
    	
    	if(!li.isEmpty())
		{
			req.setAttribute("view", li);
			req.getRequestDispatcher("ViewCustProductJSP.jsp").forward(req, resp);
			
		}
		else
		{
			PrintWriter pw=resp.getWriter();
			pw.println("invalid....");
		}
    }
}
