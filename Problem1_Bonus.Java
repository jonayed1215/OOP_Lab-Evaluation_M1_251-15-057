package com.mycompany.problem1_251-15-057_68m1_Jonayed_hossan;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); 
        double s = sc.nextDouble(); 
        double p;
        if (s <= 2000.00)
        { 
            p = 15; 
        } else if (s <= 4000.00)
        { 
            p = 10; 
        } else if (s <= 6000.00)
        { 
            p = 7; 
        } else 
        { 
            p = 4; 
        }
        double i = s * p / 100; 
        double news = s + i; 
        System.out.println("New salary: %.2f%", news); 
        System.out.println("Increase: %.2f%",i); 
  
 

    }
}
