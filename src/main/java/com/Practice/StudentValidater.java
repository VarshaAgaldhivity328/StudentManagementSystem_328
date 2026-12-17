package com.Practice;
public class StudentValidater {
    public static boolean ageValidation(int age){
        boolean validage=false;
        if((age>=16&&age<=100)){
            validage=true;
        }
        return validage;
    }
    public static boolean nameValidation(String name){
      boolean b=true;
        if(name==null||name.trim().length()<2||(!name.trim().matches("[a-zA-Z ]{2,}"))){
            b=false;
        }
        return b;
    }
    // public static boolean emailValidation(String email){
    //     boolean b=true;
    //     int a=email.indexOf('@');
    //    //  int c = email.lastIndexOf('.');
    //    if(!email.contains("@gamail.com")||!email.contains("@yahoo.com")){
    //         b=false;
    //     }
    //     if(email==null||email.trim().isEmpty()){
    //        b=false;
    //     }
        
    //    return  b;
    // }
    public static boolean emailValidation(String email) {

    if (email == null || email.trim().isEmpty()) {
        return false;
    }
   boolean b=true;
    int at = email.indexOf('@');
    int dot = email.lastIndexOf('.');
    if(email.contains("@gmail.com")||email.contains("@yahoo.com")){
  b=true;
    }
    else{
        b=false;
    }

    return at > 0 && dot > at + 1 && dot < email.length() - 1&&b;
}
}
