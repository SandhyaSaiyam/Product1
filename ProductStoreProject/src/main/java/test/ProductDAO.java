package test;
import java.sql.*;

public class ProductDAO 
{
	int k=0;
	public int insertProduct(ProductBean pb)
	{
	
	try
	{
	Connection con=DBConnection.getCon();
	
	PreparedStatement ps=con.prepareStatement
			("insert into productinfo values(?,?,?,?)" );
	ps.setInt(1,pb.getPcode() );
	ps.setString(2, pb.getPname());
	ps.setInt(3, pb.getPprice());
	ps.setInt(4, pb.getPstock());
	
	 k = ps.executeUpdate();
	
	
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
    return k;
	}
}
