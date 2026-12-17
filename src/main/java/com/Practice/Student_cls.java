package com.Practice;

public class Student_cls {
    private int id;
    private String name;
    private String email;
    private int age;
    private String course;
    public Student_cls(int id, int age,String name,String email,String course){
        this.course=course;
        this.age=age;
        this.name=name;
        this.id=id;
        this.email=email;
    }
    public int get_id(){
        return id;
    }
    public int get_age(){
        return age;
    }
    public String get_name(){
        return name;
    }
    public String get_course(){
        return course;
    }
    public String get_email(){
        return email;
    }
}
