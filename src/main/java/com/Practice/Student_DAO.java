package com.Practice;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
//import java.sql.ResultSet;

public class Student_DAO {
    Scanner sc=new Scanner(System.in);
    public List<Student_cls>  getAllStudents(){
        List<Student_cls> students=new ArrayList<>();
        try(Connection c=DBconnection.getConnection();
               PreparedStatement p=c.prepareStatement("select * from student_cls");
            ResultSet r=p.executeQuery();){
                while(r.next()){
                    Student_cls s=new Student_cls(r.getInt("id"),r.getInt("age"),r.getString("name"),r.getString("email"),r.getString("course"));
                    students.add(s);
                }
            }
            catch(SQLException e){
                System.out.println("The Eroor Has Occured While adding The Data:");
            }
        return students;
    }
        public void addStudent(Student_cls stu){
          String q1="Insert into student_cls VAlues(?,?,?,?,?)";
       try(Connection c=DBconnection.getConnection();
    PreparedStatement ps1=c.prepareStatement(q1);){
        ps1.setInt(1,stu.get_id());
        ps1.setInt(2,stu.get_age());
        ps1.setString(3,stu.get_name());
        ps1.setString(4,stu.get_email());
        ps1.setString(5,stu.get_course());
        ps1.executeUpdate();
        System.out.println("The student got added successfully:");
        }
        catch(SQLIntegrityConstraintViolationException e){
            System.out.println("Duplicate ID found:");
        }
       catch(SQLException e){
        System.out.println("The error has occured:"+e);
       }

    }
    public void displayStudents(){
        String q1="SELECT * FROM Student_cls";
        try(Connection c1=DBconnection.getConnection();
            PreparedStatement ps=c1.prepareStatement(q1);
                ResultSet rs=ps.executeQuery();){
                    while(rs.next()){
                        System.out.println("The student name id is:"+rs.getInt("id")+"\nAge:"+rs.getInt("Age")+"\nName:"+rs.getString("name")+"\nemail:"+rs.getString("email")+"\nCourse:"+rs.getString("Course"));
                    }
            }
            catch(SQLException e){
               // System.out.println("Error occured while reading student data:"+e);
               System.out.println("The database error has occured:"+e.getMessage());
              System.out.println("The error code is:"+e.getErrorCode());
              System.out.println("The SQL state is:"+e.getSQLState());
            }
    }
    public boolean updateStudent(int id,int age, String name,String email,String course){
        String q="Update student_cls set Age=?,name=?,email=?,course=? where id=?";
        try(Connection c=DBconnection.getConnection();
    PreparedStatement ps=c.prepareStatement(q);){
              ps.setInt(1,age);
              ps.setString(2,name);
              ps.setString(3,email);
              ps.setString(4,course);
               ps.setInt(5,id);
        int row=ps.executeUpdate();
        if(row>0){
           // System.out.println("The updation is done successfully:");
           return true;
        }
    }
    catch(SQLException e)
{
    System.out.println("The error has occurred while updating:+e");
}   
return false;
 }
 public boolean deleteStudent(){
        String q="delete from  student_cls  where id=?";
        try(Connection c=DBconnection.getConnection();
    PreparedStatement ps=c.prepareStatement(q);){
        System.out.println("Enter the id value to delete the student:");
        int id=sc.nextInt();
                ps.setInt(1,id);
        int row=ps.executeUpdate();
        if(row>0){
          //  System.out.println("The deletion is done successfully:");
          return true;
        }
    }
    catch(SQLException e)
{
    System.out.println("The error has occurred while deleting:"+e);
}   
return false;
 }
 public Student_cls searchStudent(int id){
    try(Connection c=DBconnection.getConnection();
          PreparedStatement p=c.prepareStatement("SELECT * from student_cls where id=?");){
            p.setInt(1,id);
            try(ResultSet r=p.executeQuery();){
                if(r.next()){
                    return new Student_cls(r.getInt("id"),r.getInt("age"),r.getString("name"),r.getString("email"),r.getString("course"));
                }
            }
         }
            catch(SQLException e){
                System.out.println("The error is:"+e.getMessage());
            }
            return null;
 }
}
