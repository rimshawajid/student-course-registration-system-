package com.rimsha.registration;
import java.sql.*;
public final class Database {
 private Database(){}
 public static Connection getConnection() throws SQLException {
  String url=System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3306/course_registration");
  String user=System.getenv().getOrDefault("DB_USERNAME","root");
  String pass=System.getenv().getOrDefault("DB_PASSWORD","");
  return DriverManager.getConnection(url,user,pass);
 }
}