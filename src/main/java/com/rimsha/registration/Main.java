package com.rimsha.registration;
import java.sql.*;
import java.util.Scanner;
public class Main {
 private static final Scanner in=new Scanner(System.in);
 public static void main(String[] args){
  boolean run=true;
  while(run){
   System.out.println("\n1 Add student  2 View students  3 Add course  4 Register student  5 View registrations  6 Exit");
   System.out.print("Choice: ");
   try { switch(in.nextLine().trim()){
    case "1" -> addStudent(); case "2" -> viewStudents(); case "3" -> addCourse();
    case "4" -> register(); case "5" -> viewRegistrations(); case "6" -> run=false;
    default -> System.out.println("Invalid option");
   }} catch(Exception e){System.out.println("Operation failed: "+e.getMessage());}
  }
 }
 private static void addStudent() throws SQLException {
  System.out.print("Name: "); String n=in.nextLine(); System.out.print("Email: "); String e=in.nextLine();
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO students(name,email) VALUES(?,?)")){
   p.setString(1,n);p.setString(2,e);p.executeUpdate();System.out.println("Student added.");
  }
 }
 private static void viewStudents() throws SQLException {
  try(Connection c=Database.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM students")){
   while(r.next())System.out.printf("%d | %s | %s%n",r.getInt("id"),r.getString("name"),r.getString("email"));
  }
 }
 private static void addCourse() throws SQLException {
  System.out.print("Title: ");String t=in.nextLine();System.out.print("Description: ");String d=in.nextLine();
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO courses(title,description) VALUES(?,?)")){
   p.setString(1,t);p.setString(2,d);p.executeUpdate();System.out.println("Course added.");
  }
 }
 private static void register() throws SQLException {
  System.out.print("Student ID: ");int sid=Integer.parseInt(in.nextLine());System.out.print("Course ID: ");int cid=Integer.parseInt(in.nextLine());
  try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO registrations(student_id,course_id) VALUES(?,?)")){
   p.setInt(1,sid);p.setInt(2,cid);p.executeUpdate();System.out.println("Registration saved.");
  }
 }
 private static void viewRegistrations() throws SQLException {
  String q="SELECT r.id,s.name student,c.title course,r.registered_at FROM registrations r JOIN students s ON s.id=r.student_id JOIN courses c ON c.id=r.course_id";
  try(Connection c=Database.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){
   while(r.next())System.out.printf("%d | %s | %s | %s%n",r.getInt("id"),r.getString("student"),r.getString("course"),r.getTimestamp("registered_at"));
  }
 }
}