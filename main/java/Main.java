package main.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
	 public static void main(String[]args) throws SQLException {
		  
		   
		   try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {

			e.printStackTrace();
		}
		  
			  String url="jdbc:mysql://localhost:3307/parulu";
			Connection conn= DriverManager.getConnection(url,"root","1013");
			
			if(conn!=null) {
				System.out.println("connected");
			}
			else {
				System.out.println("Not-connected");
			}
			
//			//else step-4
//			Statement st= conn.createStatement();
//			st.executeUpdate("insert into stud values(007,'Raj','IT',80000,80500)");
//			System.out.println("Inserted");
			
			//Step-4
			PreparedStatement st=conn.prepareStatement("update student set roll_no = 4 where s_name = 'Mark'");
			
			//Step-5
			int count=st.executeUpdate();
			System.out.println(count+" rows affected");
			
			PreparedStatement st=conn.prepareStatement("select * from student");
			ResultSet set= st.executeQuery();
			while(set.next()) {
				System.out.println( set.getInt("roll_no") +" "+set.getString("s_name") +" "+set.getInt("age") );
			}
			
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter student Roll_num: ");
			int id = sc.nextInt();
			
			System.out.println("Enter your Name: ");
			String name = sc.next();
			
			System.out.println("Enter your age: ");
			int age = sc.nextInt();
			
			PreparedStatement st=conn.prepareStatement(" insert into student values(?,?,?) ");
			st.setInt(1, roll_num);
			st.setString(2, name);
			st.setInt(3, age);
			
			
			int count = st.executeUpdate();
			System.out.println("Your data inserted");
			
			
	 }
}
