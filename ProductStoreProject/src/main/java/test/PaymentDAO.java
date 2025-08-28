package test;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;


public class PaymentDAO implements Serializable
{
	int k=0;
	public int pay(String pcode,String qty)
	{
	
	try
	{
		Connection con=DBConnection.getCon();
		PreparedStatement ps=con.prepareStatement
				("update productinfo set pstock=pstock-? where pcode=?");
		
		ps.setString(1, qty);
		ps.setString(2, pcode);
		
		
	 k = ps.executeUpdate();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
   
	return  k;
 }
}