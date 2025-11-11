package com.poly.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class XJDBC {
	 static String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver"; 
	 static String dburl = "jdbc:sqlserver://localhost;databaseName=LAB6;encrypt=true;trustServerCertificate=true;"; 
	 static String username = "sa"; 
	 static String password = "123"; 
	  
	 static { 
	  try { // nạp driver 
	   Class.forName(driver); 
	  } catch (ClassNotFoundException e) { 
	   throw new RuntimeException(e); 
	  } 
	 } 
	 /**Mở kết nối*/ 
	 public static Connection getConnection() throws SQLException { 
	  return DriverManager.getConnection(dburl, username, password); 
	 } 
	 /**Thao tác dữ liệu*/ 
	 public static int executeUpdate(String sql) throws SQLException { 
	  Connection connection = getConnection(); 
	  Statement statement = connection.createStatement(); 
	  return statement.executeUpdate(sql); 
	 } 
	 /**Truy vấn dữ liệu*/ 
	 public static ResultSet executeQuery(String sql) throws SQLException { 
	  Connection connection = getConnection(); 
	  Statement statement = connection.createStatement(); 
	  return statement.executeQuery(sql); 
	 }
}
