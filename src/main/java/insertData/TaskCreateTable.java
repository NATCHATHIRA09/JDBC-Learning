package insertData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TaskCreateTable {
public static void main(String[] args) {
	try {
		Class.forName("org.postgresql.Driver");
		String url = "jdbc:postgresql://localhost:5432/learning_advjava?user=postgres&password=root";
		Connection connection = DriverManager.getConnection(url);
		String sql = "create table Product(pid integer primary key,name character varying,price double precision,ratings double precision)";
		Statement statement = connection.createStatement();
		System.out.println("Table has been created");
		// INSERT DATA 1
//		String insertQuery1 = "insert into product values(101,'mouse',500)";
//		statement.execute(insertQuery1);
//		System.out.println("First data inserted");
		
		// INSERT DATA 1
//		String insertQuery2 = "insert into product values(102,'keyboard',1000,3.7)";
//		statement.execute(insertQuery2);
//		System.out.println("Second  data inserted");
		
		// UPDATE 
//		String updateQuery = "update product set ratings=3.6 where pid = 101";
//		statement.execute(updateQuery);
//		System.out.println("Data updated");
		
		// DELETE
		String deleteQuery = "delete from product where pid = 102";
		statement.execute(deleteQuery);
		System.out.println("Data deleted");
		
		// CLOSE CONNECTION
		connection.close();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
