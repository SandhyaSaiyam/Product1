package test;
import java.sql.*;
import java.util.*;

public class ViewAllProductsDAO 
{
	
	ProductBean pb=null;
	
	public List<ProductBean> view()
	{
		List<ProductBean> l=new ArrayList<>();
	try
	{
		Connection con=DBConnection.getCon();
		PreparedStatement ps=con.prepareStatement
				("select*from productinfo");
		ResultSet rs = ps.executeQuery();
		while(rs.next())
		{
			pb=new ProductBean();
			
			pb.setPcode(rs.getInt(1));
			pb.setPname(rs.getString(2));
			pb.setPprice(rs.getInt(3));
			pb.setPstock(rs.getInt(4));
			l.add(pb);
			
		}
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	
	return  l;
	}
}
