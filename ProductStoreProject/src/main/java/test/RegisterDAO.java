package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterDAO {

	public int register(AdminBean ab)
	{
		int k=0;
		
		try
		{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("insert into admininfo values(?,?,?,?,?)");
			ps.setString(1, ab.getFullName());
			ps.setString(2, ab.getEmailAddress());
			ps.setLong(3, ab.getPhoneNumber());
			ps.setString(4, ab.getPassword());
			ps.setString(5, ab.getConfirmPassword());
			
			k=ps.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return k;
	}
}
