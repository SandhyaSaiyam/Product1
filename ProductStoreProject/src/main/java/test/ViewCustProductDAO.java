package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class ViewCustProductDAO 
{
	ProductBean cb=null;
	public List<ProductBean> viewAll()
	{
		List<ProductBean> l=new ArrayList<>();
		
		
		
		try
		{
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement
					("select*from productinfo;");
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
			cb=new  ProductBean();
			  
			cb.setPcode(rs.getInt(1));
			cb.setPname(rs.getString(2));
			cb.setPprice(rs.getInt(3));
			cb.setPstock(rs.getInt(4));
			l.add(cb);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return l;
	}

}
