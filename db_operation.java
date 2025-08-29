package demo_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.cj.xdevapi.Statement;

public class db_operation {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/STUDENTdb";
			String username="root";
			String password="root";
			
			Connection con=DriverManager.getConnection(url, username, password);
			if(con.isClosed()) {
				System.out.println("Connection got closed..");
				
			}
			else {
				System.out.println("Connection got established...");
			}
			
			
			String query="create table student(id int(20) primary key auto_increment,name varchar(200) not null,city varchar(200))";
			java.sql.Statement statement=con.createStatement();
			statement.executeUpdate(query);
			System.out.println("table got created");
			con.close();
			
		}
       catch(Exception e) {
    	   
    	   e.printStackTrace();
    	   
    	   
       }
	}

}
