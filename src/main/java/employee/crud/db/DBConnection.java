package employee.crud.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	
	public static final String dbURL = "jdbc:mysql://localhost:3306/employee_db";
	public static final String dbUsername = "root";
	public static final String dbPassword = "admin123";
	
	public static Connection getConnection(){
		System.out.println("Start Connection ");
		try {
			//Load Mysql JDBC Driver
			Class.forName("com.mysql.jdbc.Driver");
			//Open connection
			connection = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			if (connection !=null) {
				System.out.print("Connected!!");
				return connection;
			}
			else {
				System.out.println("Connection Issues!!");
				return null;
			}
		}
		catch(Exception e) {
			System.out.print("Exception in DB Connection!! "+ e.getMessage());
			e.printStackTrace();
			return null;
		}
		
	}
	public static Connection connection = getConnection();
	public static void main(String[] args) {
		System.out.println(DBConnection.connection);
		
	}
}
