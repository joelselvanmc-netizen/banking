package banking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class bankingsystem {
	static Scanner sc=new Scanner(System.in);
	public static void reg(Connection con) throws SQLException
	{
		String qu="insert into user(name,email,pin) values(?,?,?) ";
		System.out.println("Enter the Name:");
		String name=sc.next();
		System.out.println("Enter the Email:");
		String email=sc.next();
		System.out.println("Enter the Pin:");
		int pin=sc.nextInt();
		PreparedStatement pst=con.prepareStatement(qu);
		pst.setString(1, name);
		pst.setString(2, email);
		pst.setInt(3, pin);
		int r=pst.executeUpdate();
		if(r>0)
		{
			System.out.println("Registered Succesfully");
		}
	}
	public static void log(Connection con) throws SQLException
	{
		System.out.println("Enter the Email:");
		String email=sc.next();
		System.out.println("Enter the Pin:");
		int pin=sc.nextInt();
		String table="select * from user where email=? and pin=?";
		PreparedStatement pst=con.prepareStatement(table);
		 pst.setString(1, email);
		 pst.setInt(2, pin);
		 ResultSet rs=pst.executeQuery();
		 if(rs.next()) 
		   {
			   System.out.println("Logged in succesfully");	
			   int c;
			   do {
				   System.out.println("Enter the choice:\n1.Create Account\n2.Login in Succesfully\n3.exit");
				   c=sc.nextInt();
				   switch(c)
				   {
				   case 1:
					   ca(con);
					   break;
				   case 2:
					   ls(con);
					   break;
				   case 3:
					   System.out.println("Thank You");
					   break;
				   }
			   }while(c!=3);
		   }
		 else
		 {
			 System.out.println("Logged in Error");		
		 }
	}
	public static void ca(Connection con) throws SQLException 
	{
		String qu="insert into accont(name,email,pin,blance) values(?,?,?,?) ";
		System.out.println("Enter the Name:");
		String name=sc.next();
		System.out.println("Enter the Email:");
		String email=sc.next();
		System.out.println("Enter the Pin:");
		int pin=sc.nextInt();
		System.out.println("Enter the Intial Amount:");
		int a=sc.nextInt();
		PreparedStatement pst=con.prepareStatement(qu);
		pst.setString(1, name);
		pst.setString(2, email);
		pst.setInt(3, pin);
		pst.setInt(4, a);
		int r=pst.executeUpdate();
		if(r>0)
		{
			System.out.println("Account Created");
			String table="select acc from accont where email=?";
			PreparedStatement ps=con.prepareStatement(table);
			 ps.setString(1, email);
			 ResultSet rs=ps.executeQuery();
			 rs.next();
			 System.out.println("Account number:"+rs.getInt(1));
		}
	}
	public static void ls(Connection con) throws SQLException {
		System.out.println("Enter the Email:");
		String email=sc.next();
		System.out.println("Enter the Pin:");
		int pin=sc.nextInt();
		String table="select * from accont where email=? and pin=?";
		PreparedStatement pst=con.prepareStatement(table);
		 pst.setString(1, email);
		 pst.setInt(2, pin);
		 ResultSet rs=pst.executeQuery();
		 if(rs.next()) 
		   {
			   System.out.println("Logged in succesfully");	
			   int c;
			   do {
				   System.out.println("Enter the choice:\n1.Credit\n2.Debit\n3.Transer\n4.Check Balance\n5.exit");
				   c=sc.nextInt();
				   switch(c)
				   {
				   case 1:
					   cr(email,con);
					   break;
				   case 2:
					   de(email,con);
					   break;
				   case 3:
					   tr(email,con);
					   break;
				   case 4:
					   cb(email,con);
					   break;
				   case 5:
					   System.out.println("Thank You");
					   break;
				   }
			   }while(c!=5);
		   }
		 else
		 {
			 System.out.println("Logged in Error");		
		 }
	}
	public static void cr(String email,Connection con) throws SQLException{
		System.out.println("  Add a amount ");
		int ta=sc.nextInt();
		String q1="update accont set blance=blance+? where email=?";
		PreparedStatement ps=con.prepareStatement(q1);
		ps.setInt(1, ta);
		ps.setString(2, email);
		ps.executeLargeUpdate();
	}
	public static void de(String email,Connection con) throws SQLException {
		System.out.println(" debit amount ");
		int ta=sc.nextInt();
		String q1="update accont set blance=blance-? where email=?";
		PreparedStatement ps=con.prepareStatement(q1);
		ps.setInt(1, ta);
		ps.setString(2, email);
		ps.executeLargeUpdate();
		
	}
	public static void tr(String email,Connection con) throws SQLException {
		System.out.println("Account to be transfer to");
		String te=sc.next();
		System.out.println(" amount to be transfered");
		int ta=sc.nextInt();
		String q1="update accont set blance=blance-? where email=?";
		PreparedStatement ps=con.prepareStatement(q1);
		ps.setInt(1, ta);
		ps.setString(2, email);
		ps.executeLargeUpdate();
		String q2="update accont set blance=blance+? where email=?";
		PreparedStatement ps3=con.prepareStatement(q2);
		ps3.setInt(1, ta);
		ps3.setString(2, te);		
		ps3.executeLargeUpdate();
	}
	public static void cb(String email,Connection con) throws SQLException {
		String q="select blance from accont where email=?";
		PreparedStatement ps=con.prepareStatement(q);
		ps.setString(1,email);
		ResultSet sr=ps.executeQuery();
		if(sr.next())
		{
			System.out.println("blance"+sr.getInt(1));
		}
	}
	public static void main(String[] args) 
	{	
		
		int c;
		String url="jdbc:mysql://localhost:3306/bankingsystem";
		   String username="root";
		   String password="tiger";
		   try {
		   Connection con=DriverManager.getConnection(url,username,password);
		   do {
			   System.out.println("Enter the choice:\n1.Register\n2.login\n3.exit");
			   c=sc.nextInt();
			   switch(c)
			   {
			   case 1:
				   reg(con);
				   break;
			   case 2:
				   log(con);
				   break;
			   case 3:
				   System.out.println("Thank You");
				   break;
			   }
		   }while(c!=3);
		   }
		   catch(Exception e) {
			   System.out.println(e);
		   }
				
	}
	
	
}
