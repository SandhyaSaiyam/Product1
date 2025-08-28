package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerRegisterDAO
{
	public int customerRegister(CustomerRegisterBean cb)
	{
		
		int k=0;
		try
		{
		Connection con=DBConnection.getCon();
		PreparedStatement ps=con.prepareStatement
				("insert into customerRegister values(?,?,?,?,?,?)");
		
		   ps.setString(1,cb.getUserName() );
		   ps.setString(2, cb.getPassword());
		   ps.setString(3, cb.getFirstName());
		   ps.setString(4, cb.getLastName());
		   ps.setString(5, cb.getGmail());
		   ps.setLong(6, cb.getPhoneNumber());
		   
		   k=ps.executeUpdate();
		   
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return k;
	}

}
