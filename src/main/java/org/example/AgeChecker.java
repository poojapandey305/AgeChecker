package org.example;

public class AgeChecker {

    public static void checkAge(int age){
        if(age<13){
            System.out.println("you are too young to sign up");
        }
        else if (age <= 17){
            System.out.println("you can signup with parents permission.");
        }
        else{
            System.out.println("Welcome! you can sign up");
        }
    }
}
