package HandlingDBConnection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

public class CreateConnection {
	
	static Object obj = null;
	
	@Test
	public static Object dbConnection(int x) throws SQLException 
	{
		Connection ct = null;
		Statement mysqlst = null;
		ResultSet myRs = null;
	try {
		ct = DriverManager.getConnection("jdbc:mysql://localhost:3306/mypracticeschema", "root", "root");
		mysqlst = ct.createStatement();
		myRs = mysqlst.executeQuery("SELECT * FROM mypracticeschema.employees LIMIT 1");
		
		while(myRs.next())
		     {		
			  obj = myRs.getString(x);		
			  System.out.println(obj);
		     }
	    } finally {
	        // Real-time must-have: Always close your DB connections!
	        if (myRs != null) myRs.close();
	        if (mysqlst != null) mysqlst.close();
	        if (ct != null) ct.close();
	              }
	       return obj;	
	 }
                                }