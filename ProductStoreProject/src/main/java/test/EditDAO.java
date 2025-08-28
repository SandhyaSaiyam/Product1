package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class EditDAO 
{
	ProductBean pb=null; 
	public  ProductBean edit(int pcode)
	{
		
		
	try
	{
		 Connection con=DBConnection.getCon();
		 PreparedStatement ps=con.prepareStatement
				 ("select * from productinfo where pcode=?");
		 
		 ps.setInt(1, pcode);
		 ResultSet rs = ps.executeQuery();
		 
		if(rs.next())
		{
			pb=new ProductBean();
			
			pb.setPcode(rs.getInt(1));
			pb.setPname(rs.getString(2));
			pb.setPprice(rs.getInt(3));
			pb.setPstock(rs.getInt(4));
			
		}
		
		 
	}
	catch(Exception e)
	{
		e.printStackTrace();
	} 
	return  pb;
	}
}
