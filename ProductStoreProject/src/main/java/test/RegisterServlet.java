package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet  extends HttpServlet
{
  @Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	  AdminBean ab=null;
	  String fn = req.getParameter("fn");
	  String email = req.getParameter("e");
	  long phone = Long.parseLong(req.getParameter("n"));
	  String pass = req.getParameter("p");
	  String cp = req.getParameter("cp");
	 
	  if(!cp.equals(pass))
	  {
		  req.setAttribute("msg", "Conform Password is Invalid....");
		  req.getRequestDispatcher("Msg.jsp").forward(req, resp);
	  }
	  else
	  {
		  ab=new AdminBean();
		  ab.setFullName(fn);
		  ab.setEmailAddress(email);
		  ab.setPhoneNumber(phone);
		  ab.setPassword(pass);
		  ab.setConfirmPassword(cp);
	  }
	  int k=new RegisterDAO().register(ab);
	  if(k>0)
	  {
		  req.setAttribute("msg", "Registered Successful....");
//		  resp.getWriter().println("Registered Successfull.....");
	  }
	  else 
	  {
		  req.setAttribute("msg", "Registered Unsuccessful....");
	  }
	req.getRequestDispatcher("Msg.jsp").forward(req, resp);
	
}
}
