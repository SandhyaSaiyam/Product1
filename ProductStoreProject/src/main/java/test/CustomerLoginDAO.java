package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO 
{
	public CustomerRegisterBean customerlogin(String username,String password)
	{
		CustomerRegisterBean cb=null;
		try
		{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement
					("select*from customerRegister where username=? and password=?");
			ps.setString(1,username );
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
           
			if(rs.next())
			{
				cb=new  CustomerRegisterBean();
				cb.setUserName(rs.getString(1));
				cb.setPassword(rs.getString(2));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return  cb;
	}

}
