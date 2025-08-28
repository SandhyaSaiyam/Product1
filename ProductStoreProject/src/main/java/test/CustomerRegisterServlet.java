package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/customerRegister")
public class CustomerRegisterServlet extends HttpServlet
{
	CustomerRegisterBean cb=null;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String un=req.getParameter("un");
		String pass=req.getParameter("pw");
		String fn=req.getParameter("fn");
		String ln=req.getParameter("ln");
		String gmail=req.getParameter("e");
		int pn=Integer.parseInt(req.getParameter("pn"));
		
		cb=new  CustomerRegisterBean();
	 cb.setUserName(un);
	  cb.setPassword(pass);
	  cb.setFirstName(fn);
	  cb.setLastName(ln);
	  cb.setGmail(gmail);
	  cb.setPhoneNumber(pn);
		
	  int k= new CustomerRegisterDAO().customerRegister(cb);
	  if(k>0)
	  {
		  req.setAttribute("msg", "customer registered sucessfully....");
	  }
	  else
	  {
		  req.setAttribute("msg", "customer not registered sucessfully...");
	  }
	  req.getRequestDispatcher("Msg.jsp").forward(req, resp);
	}

}
