package com.mycompany.simple_banking_system;

import java.util.Scanner;

public class Simple_Banking_System {
  
  
    static String[] user_names = new String[100];
    static double[] balance = new double[100];
    static boolean[] is_created = new boolean[100]; 

    static int counter = 0; 
    
    
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("===============================\n"
                             + "==== Simple Bsnking System ====\n"
                             + "===============================");

            System.out.println("1. Create Account\n"
                             + "2. Deposit\n"
                             + "3. Withdraw\n"
                             + "4. View Balance\n"
                             + "5. Exit");
            
            System.out.print("Enter your choice: ");

            choice = in.nextInt();

            if (choice == 1) {
                creat_accaunt();
            }
            else if (choice == 2) {
                deposit();
            }
            else if (choice == 3) {
                withdraw();
            }
            else if (choice == 4){
                show_balance();        
            }
            else if (choice == 5) {
                System.out.println("Thank you for using Simple Banking System.");
            } 
            else {
                System.out.println("invaled choice , please try again.");
            }
            System.out.println("");
        } while (choice != 5);

    }

//  1. Create Account method
    public static void creat_accaunt() {
        System.out.print("Enter your name: ");
        user_names[counter] = in.next();
        balance[counter] = 0;  
        is_created[counter] = true;
        System.out.println("Account created successfully.");
        System.out.println("Welcome , " + user_names[counter]);
        counter++;
        
    }

//    2. Deposit method
    public static void deposit() {
        
        System.out.print("Enter a number of accaunt : ");
        int num = in.nextInt();
        if (is_created[num - 1] == true && num > 0) { 
            System.out.print("Enter deposit amount: ");
            double deposit = in.nextDouble();
            if (deposit > 0) { 
              
                balance[num - 1] += deposit;  
                System.out.println("Deposit successful.");
            } else {
                System.out.println("Error: Invalid amount.");
            }
        } else {
            System.out.println("Error: Please create an account first");
        }
    }

//    3. Withdraw method
    public static void withdraw() {
        System.out.print("Enter a number of accaunt : ");
        int num = in.nextInt();
        if (is_created[num - 1] == true && num > 0) {
            System.out.print("Enter withdrawal amount: ");
            double withraw = in.nextDouble();

            if (withraw > 0 && withraw <= balance[num - 1]) { 
                balance[num - 1] -= withraw; 
                
                System.out.println("withdrawal successful.");
            } else {
                System.out.println("Error: Insufficient balance.");
            }
        } else {
            System.out.println("Error: Please create an account first");
        }
    }
    
//    4. View Balance method
    public static void show_balance(){  
        System.out.print("Enter a number of accaunt : ");
        int num = in.nextInt();
        if (is_created[num - 1] == true && num > 0) {
            System.out.println("Current Balance: "+balance[num-1]);
        }
        else
            System.out.println("Error: Please create an account first Or invalid vlaue");
    }
}
