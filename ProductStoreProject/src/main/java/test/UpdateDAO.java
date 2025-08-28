package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateDAO 
{
	int k=0;
	public int update(String code,String pprice,int pstock)
	{
		try
		{
		Connection con=DBConnection.getCon();
		PreparedStatement ps=con.prepareStatement
				("update productinfo set pprice=? ,pstock=? where pcode=?");
		
		ps.setString(1, pprice);
		ps.setInt(2, pstock);
		ps.setString(3, code);
		
		   k = ps.executeUpdate();
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return k;
	}

}
