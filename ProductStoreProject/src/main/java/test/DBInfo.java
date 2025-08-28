package test;

public interface DBInfo 
{
	public static final String driver="oracle.jdbc.driver.OracleDriver";
	

	String dburl="jdbc:oracle:thin:@localhost:1521:xe";
	String dbUName="system";
	String dbpword="manager";
}
