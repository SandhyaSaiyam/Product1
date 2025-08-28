package test;

import java.io.PrintWriter;
import java.sql.*;
import java.util.*;

public class LoginDAO 
{
	AdminBean ab=null;
	public  AdminBean  login(String fullname,String password)
	{
		//System.out.println(fullname+"  "+password);
		
		try
		{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement
					("select * from admininfo where fullname=? and password=?");
			
			ps.setString(1, fullname);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next())
			{
				ab=new AdminBean();
				ab.setFullName(rs.getString(1));
				ab.setEmailAddress(rs.getString(2));
				ab.setPhoneNumber(rs.getLong(3));
				ab.setPassword(rs.getString(4));
				ab.setConfirmPassword(rs.getString(5));
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		//System.out.println(ab);
		return  ab;			
				
				
	}

}
