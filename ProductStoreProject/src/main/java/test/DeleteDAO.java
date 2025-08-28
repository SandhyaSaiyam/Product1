package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

import oracle.jdbc.proxy.annotation.Pre;

public class DeleteDAO 
{
	int k;
	public int delete(String pcode)
	{
		
		try
		{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement
					("delete from productinfo where pcode=?");
			ps.setString(1, pcode);
			ps.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return k;
	}

}
