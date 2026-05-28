package insertData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// step - 1 load or Register
        try {
			Class.forName("org.postgresql.Driver");
			
			// step - 2 Establish Connection
			String url = "jdbc:postgresql://localhost:5432/learning_advjava";
			String user = "postgres";
			String password = "root";
			Connection connection = DriverManager.getConnection(url,user,password);
			
			// step 3: Prepare statement
			String sql = "insert into student values(108,'Binga',45.2,true,'2001-01-01',420)";
			Statement statement = connection.createStatement();
			
			//step - 4
			statement.execute(sql);
			
			// step - 5
			connection.close();
			System.out.println("Data saved successfully");
		} 
        catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
