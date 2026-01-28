package com.learn.calculator_java;

import java.util.Scanner;



public class java_calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number :");
        double a = scan.nextDouble();
        System.out.print("Enter a number :");
        double b = scan.nextDouble();
        System.out.print("Enter a operation symbol :");
        char sym = scan.next().charAt(0);
//        System.out.println(sym);

        double result;
        switch (sym){
            case '-':
                result = a - b;
                break;
            case '+':
                result = a + b;
                break;
            case '/':
                result = a /b;
                break;
            case '*':
                result = a *b;
                break;
            default:
                System.out.println("Teriyalla bro start from first.");
                return;
        }
        System.out.println("The output is :"+ result);

    }
}
