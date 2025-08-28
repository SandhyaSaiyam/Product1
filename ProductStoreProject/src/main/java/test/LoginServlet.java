package test;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet  extends HttpServlet
{
	AdminBean ab=null;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		
		String fn=req.getParameter("fn");
		String pass = req.getParameter("p");
		
		
		AdminBean ab=new LoginDAO().login(fn, pass);
		if(ab!=null)
		{
			req.setAttribute("ab", ab);
			req.getRequestDispatcher("loginJSP.jsp").forward(req, resp);
			
			
		}
		else
		{
			req.setAttribute("msg", "login is  not sucessfull...........");
			req.getRequestDispatcher("Msg.jsp").forward(req, resp);
			
		}
	}
	

}
