package com.Practice;
import java.util.Scanner;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        try{
         Connection c=DBconnection.getConnection();
         System.out.println("The connection has created:");
        }
        catch(SQLException e){
         System.out.println("Error:"+e);
        }
        Scanner sc=new Scanner(System.in);
        int i=1;
        Student_DAO s=new Student_DAO();


        while(i==1){ 
       System.out.println("Enter your choice:\t 1 for adding student\t 2 for displaying\t 3 for updating \t 4 for deleting\t 5 to search\t 6 to exit");
        int choice =sc.nextInt();
        switch(choice){

            case 1:  
                      System.out.println("Enter the name of the student:");
                      String name=sc.next();
                        if(!StudentValidater.nameValidation(name)){
                            System.out.println("The entered name is invalid: please Re-enter the name");
                            break;
                        }
                      System.out.println();
                      System.out.println("Enter the id of the student:");
                    int id=sc.nextInt();
                    System.out.println("Enter the age of the student:");
                      int age=sc.nextInt();
                       if(!StudentValidater.ageValidation(age)){
                            System.out.println("The entered age is invalid: please Re-enter the age");
                            break;
                        }
                      System.out.println("Enter the email of the student:");
                      String email=sc.next();
                       if(!StudentValidater.emailValidation(email)){
                            System.out.println("The entered email is invalid: please Re-enter the email");
                            break;
                        }
                      System.out.println();
                      System.out.println("Enter the course of the student:");
                      String course=sc.next();
                      System.out.println();
                      s.addStudent(new Student_cls(id, age, name, email, course)); 
                      break;
           case 2:
                System.out.println("Displaying the students:");
               // s.displayStudents();
               Student_DAO sd=new Student_DAO();
                  List<Student_cls> students=sd.getAllStudents();
                  for(Student_cls student:students){
                        System.out.println("id:"+student.get_id());
                        System.out.println("age:"+student.get_age());
                        System.out.println("name:"+student.get_name());
                        System.out.println("email:"+student.get_email());
                        System.out.println("course:"+student.get_course());
                  }
                break;
           case 3:
                System.out.println("Updating the age of the student:");
                 System.out.println("Enter the name of the student:");
                      String uname=sc.next();
                        if(!StudentValidater.nameValidation(uname)){
                            System.out.println("The entered name is invalid: please Re-enter the name");
                            break;
                        }
                      System.out.println();
                      System.out.println("Enter the id of the student:");
                    int uid=sc.nextInt();
                    System.out.println("Enter the age of the student:");
                      int uage=sc.nextInt();
                       if(!StudentValidater.ageValidation(uage)){
                            System.out.println("The entered age is invalid: please Re-enter the age");
                            break;
                        }
                      System.out.println("Enter the email of the student the email should be of gmail or yahoo domain only:");
                      String uemail=sc.next();
                       if(!StudentValidater.emailValidation(uemail)){
                            System.out.println("The entered email is invalid: please Re-enter the email");
                            break;
                        }
                      System.out.println();
                      System.out.println("Enter the course of the student:");
                      String ucourse=sc.next();
                      System.out.println();
                    //  Student_DAO ust=new Student_DAO();
                      boolean ub=s.updateStudent(uid, uage, uname, uemail, ucourse); 
                      if(ub){
                        System.out.println("The updation is done!");
                      }
                      else{
                        System.out.println("The updation failed...");
                      }
                break;
           case 4:
                      System.out.println("deleting the student based on their id:");
                       boolean b=s.deleteStudent();
                       if(b){
                        System.out.println("The deletion is done!");
                       }
                       else{
                        System.out.println("The deletion could not bee done:");
                       }
                       break;
            case 5:
                System.out.println("Enter the id :");
                int roll=sc.nextInt();
                  // Student_DAO st=new Student_DAO();
                   Student_cls search_stu=s.searchStudent(roll);
                   if(search_stu!=null){
                   System.out.println("student name:"+search_stu.get_name());
                   System.out.println("student course:"+search_stu.get_course()); 
                    System.out.println("student age:"+search_stu.get_age());
                     System.out.println("student email:"+search_stu.get_email());
                   }
                   else{
                     System.out.println("No student found with the given id:");
                   }
                     break;

            case 6:
                   i=0;

        }
        if(i==0){
            break;
        }    
    }
        sc.close();
     }
}
