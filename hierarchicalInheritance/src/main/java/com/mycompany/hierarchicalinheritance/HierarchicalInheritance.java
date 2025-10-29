/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hierarchicalinheritance;

/**
 *
 * @author jeet
 * This is a Bank management system program. Here you can Create new accounts and can perform basic operations like deposit , withdraw ,
 * amount transfer from one account to another. You can also display all account details , a specific account details , and can check 
 * balance of any account and see previous transactions.
 * This  Program contains Array Lists to store account details. 
 * For date and time , there is a 'Date' class and i had make a constructor call of date class to fetch current date.
 * (System default date like here it shows IST - Indian Standard Time .)
 * 
 */
import java.util.*;
abstract class BankAccount{              //parent class
    ArrayList<String> transactionType = new ArrayList<>();                      //to store type of transaction
    ArrayList<Double> transactionAmount = new ArrayList<>();                    //to store the transaction amount
    ArrayList<Date> transactionDate = new ArrayList<>();                        //to store transaction date and time
    Date date;                                                                  //to fetch system date 
    String holderName ;
    int count = 0 ;                                                        //class attributes
    long contact, accountNumber ;
    double balance;
    
    public BankAccount(long accountNumber , String holderName, long contact, double balance){   //constructor
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.contact = contact ;
        this.balance = balance;
        
        
    }
    
    public void deposit(double amount ){                                        //deposit method 
        this.balance+=amount;
    }
    
    public void withdraw(double amount){                                        //withdrawl method
        this.balance-=amount;
    }
    @SuppressWarnings("unused")                                                 //to remove the 'unused calc() method' warning?There is no need to use aprent calc() method    
    abstract void calc();                                                       //Empty calc method 
        //Must be overridden by child class
    
    public void transactions(String type , double amount){                      //transacton method to store transaction details
        date = new Date();
        this.transactionDate.add(date) ;
        this.transactionType.add(type);
        this.transactionAmount.add(amount);
        count++;
        
    }
    
}

class Savings extends BankAccount{                                              //first child class of BankAccount 
   double interestRate;
   
    public Savings(long  accountNumber, String holderName, long contact,  double balance) {     //child class constructor
        super(accountNumber, holderName,contact,  balance);
        calc();
    }
    
   @Override
    public final void calc(){                                                         //to calculate rate of interest for saving accounts
        this.interestRate = 0.10 * this.balance;
        this.transactions("Interest Rate", this.interestRate);
        
    }
}

class Current extends BankAccount{                                              //second child class of BankAccount 
    double interestRate;
    
    public Current(long accountNumber, String holderName, long contact, double balance) {       //child class constructor 
        super(accountNumber, holderName, contact, balance);
        calc();
    }
    
    @Override
    public final void calc(){                                                         //to calculate rate of interest for current accounts
        this.interestRate = 0.03 * this.balance;
        this.transactions("Interest Rate", this.interestRate);
    }
}
public class HierarchicalInheritance {                                          //main class 
    // Array List to store the records of array
    static ArrayList<Savings> SavingAccounts = new ArrayList<>();               //Array List to store Savings account objects
    static ArrayList<Current>CurrentAccounts = new ArrayList<>();               //Array List to store Current account objects 
    public static Scanner sc = new Scanner(System.in);

    static String   holderName , type ,button;
    static int n ,  accounts=1  ;
    static long contact, accountNumber ;
    static double balance , amount ;
    
    public static void main(String[] args) {                                    //main method
        
        do{                                                                     //do while loop start
            try{                                                                //try block for exception handling
            System.out.println("a. create new account.");
            System.out.println("b. display all accounts.");
            System.out.println("c. display specific account.");
            System.out.println("d. diposit amount.");
            System.out.println("e. withdraw amount.");
            System.out.println("f. transfer amount.");
            System.out.println("g. check balance.");
            System.out.println("h. see transactions.");
            System.out.println("z. Exit .");
            System.out.println("Enter a switch : ");
            button = sc.nextLine();
            
            switch(button){                                                     //switch case for navigation
                case "a" -> {
                    createAccount();
                    System.out.println();
                    }
                    
                case "b" -> {
                    displayAllAccounts();
                    System.out.println();
                    }
                    
                case "c" -> {
                    System.out.println("Enter account number :");
                    accountNumber = sc.nextLong();
                    sc.nextLine();
                    displaySpecificurrentCustomerount(accountNumber);
                    System.out.println();
                    }
                    
                case "d" -> {
                    System.out.print("Enter account number :");
                    accountNumber = sc.nextLong();
        
                    System.out.print("Enter amount :");
                    amount = sc.nextDouble();
                    sc.nextLine();
                    
                    depositAmount(accountNumber ,amount);
                    System.out.println(amount+"/- diposite successfully.");
                    System.out.println();
                    }
                    
                case "e" -> {
                    System.out.print("Enter account number :");
                    accountNumber = sc.nextLong();
        
                    System.out.print("Enter amount :");
                    amount = sc.nextDouble();
                    sc.nextLine();
 
                    withdrawAmount(accountNumber , amount);
                    System.out.println(amount+"/- withdrawl successfully.");
                    System.out.println();
                    }
                    
                case "f" -> {
                    System.out.println("Enter sender account number :");
                    long senderAccId = sc.nextLong();
        
                    System.out.println("Enter reciever account number :");
                    long recieverAccId = sc.nextLong();
        
                    System.out.println("Enter amount : ");
                    amount = sc.nextDouble();
                    sc.nextLine();
                    
                    transferAmount(senderAccId, recieverAccId, amount);
                    System.out.println();
                    }
                    
                case "g" -> {
                    System.out.println("enter account number :");
                    accountNumber = sc.nextLong();
                    sc.nextLine();
                    
                    checkBalance(accountNumber);
                    System.out.println();
                    }
                case "h" ->{
                    System.out.println("Enter account number :");
                    accountNumber = sc.nextLong();
                    sc.nextLine();
                    
                    displayTransactions(accountNumber);
                }    
                case "z" -> System.out.println("Exit!");
                    
                default -> System.out.println("Enter a valid switch!");
                    
            }
            }catch(InputMismatchException e1){                                          //catch blocks to catch exceptions thrown by try block
            System.out.println("Error! This input type is not expected.");
            }catch(IndexOutOfBoundsException e2){
            System.out.println("Error! Triyng to access invaild value of the array.");
            }catch(ArithmeticException e3){
            System.out.println("Error! An arithmetic logic is invalid");
            }catch(RuntimeException e4){
            System.out.println("A runtime Exception occured!");
            }catch(Exception e5){
            System.out.println("An exception occured!");
            }
                    
            
        }while(!button.equalsIgnoreCase("z"));    
    
    }
    public static String findAccountType(long accountNumber){                              //to find account type from account id input by user
        for( Savings savingsCustomer : SavingAccounts){                                    //for each loop to fetch details from Array Lists
            if(accountNumber == savingsCustomer.accountNumber){
                return "savings";
            }
        }
        for( Current currentCustomer : CurrentAccounts){
            if(accountNumber == currentCustomer.accountNumber){
                return "current";
            }
        }
        return null;
    }
    public static void createAccount(){                                         //to create accounts 
        try{
        System.out.print("Enter number of accounts :");
        n = sc.nextInt();
        sc.nextLine();
        
        for(int i = 0 ; i < n ; i ++){
            System.out.println("Account no : "+(accounts));
            System.out.print("Enter account type : ");
            type = sc.nextLine();
        
            System.out.print("Account number : ");
            accountNumber = sc.nextLong();
            sc.nextLine();
            
            System.out.print("Account holder name : ");
            holderName = sc.nextLine();
            
            System.out.print("Enter contact number :");
            contact = sc.nextLong();
            sc.nextLine();
            
            String temp = String.valueOf(contact);
            int counter = 0;
            
            for(int digit = 0 ; digit < temp.length() ; digit++){                                 //temp is string of contact which is long type. 
                counter++;              
            }
            
            if(counter !=10 ){                                         //to count if contact is less then or greater than 10 digits
                throw new outOfRangeException("Input not applicable! Try again");
              
            }

            System.out.print("Initial account balance : ");
            balance = sc.nextDouble();
            sc.nextLine();
            
            if(type.equalsIgnoreCase("savings")){
                if(balance<1000){
                    throw new InvalidBalanceException("Exception! Savings account initial balance should be more than 1000/- .");
                }
                Savings savingsAccount = new Savings(accountNumber , holderName , contact, balance);
                
                SavingAccounts.add(savingsAccount);
                System.out.println("Account created successfully.");
                System.out.println();
                
            }
            else if(type.equalsIgnoreCase("current")){
                
                if(balance<500){
                    throw new InvalidBalanceException("Exception! Current account initial balance should be more than 500/- .");
                }
                Current currentAccount = new Current(accountNumber , holderName , contact, balance);
                CurrentAccounts.add(currentAccount);
                System.out.println("Account created successfully.");
                System.out.println();
            }
            else{
                System.out.println("Invalid type !");
            }
            accounts++;
        }
        }catch(InputMismatchException ex1){
            System.out.println("Exception! Input type not expected.");
        }catch(ArrayIndexOutOfBoundsException ex2){
            System.out.println("Exception! Trying to eccess invalid value of array.");
        }catch(Exception ex3){
            System.out.println("Exception! An unaxpected event occured.");
        }
        
    }
    public static void displayAllAccounts(){                                                        //to display all accounts 
        System.out.println("Saving accounts :");
        System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s ", "Account No.", "Name", "Contact", "Balance", "Interest Rate(10%)"  );
        System.out.println("");
        System.out.println("_________________________________________________________________________________________________________");        
        
        for( Savings savingsCustomer : SavingAccounts){
            System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s ",savingsCustomer.accountNumber , savingsCustomer.holderName, savingsCustomer.contact, savingsCustomer.balance, savingsCustomer.interestRate);
        }
        System.out.println();
        System.out.println();
        
        System.out.println("Current accounts :");
        System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s", "Account No.", "Name", "Contact", "Balance", "Interest Rate(3%)"  );
        System.out.println("");
        System.out.println("_________________________________________________________________________________________________________");        
        for( Current currentCustomer : CurrentAccounts){
            System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s",currentCustomer.accountNumber , currentCustomer.holderName, currentCustomer.contact, currentCustomer.balance, currentCustomer.interestRate );
        }
        System.out.println("");
        
    }
    public static void displaySpecificurrentCustomerount(long findId){                                          //to display a specific account from account number
        
        System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s", "Account No.", "Name", "Contact", "Balance", "Interest Rate(%)"  );
        System.out.println("");
        System.out.println("_________________________________________________________________________________________________________");        
        if(findAccountType(findId).equalsIgnoreCase("savings")){
            for(Savings savingsCustomer : SavingAccounts){
                if(savingsCustomer.accountNumber == findId){
                    System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s",savingsCustomer.accountNumber , savingsCustomer.holderName, savingsCustomer.contact, savingsCustomer.balance, savingsCustomer.interestRate);
                }
            }
            System.out.println("");
     
        }else if(findAccountType(findId).equalsIgnoreCase("current")){                              
            for( Current currentCustomer : CurrentAccounts){
                if(currentCustomer.accountNumber == findId){
            System.out.printf("%-15s | %-20s | %-12s | %-10s | %-30s",currentCustomer.accountNumber , currentCustomer.holderName, currentCustomer.contact, currentCustomer.balance, currentCustomer.interestRate);
                }
            }
            System.out.println("");
        }
        else {
            System.out.println("Account not found!");
        }
    }
    
    public static void depositAmount(long id , double amount){                   //to deposit amount
        
        if(findAccountType(id).equalsIgnoreCase("savings")){
            for(Savings savingsCustomer : SavingAccounts){
                if(savingsCustomer.accountNumber == id){
                    savingsCustomer.deposit(amount);
                    savingsCustomer.calc();
                    savingsCustomer.transactions("Diposite", amount);
                }
            }
        }
        else if(findAccountType(id).equalsIgnoreCase("current")){
            for( Current currentCustomer : CurrentAccounts){
                if(currentCustomer.accountNumber == id){
                    currentCustomer.deposit(amount);
                    currentCustomer.calc();
                    currentCustomer.transactions("Diposite", amount);
                }
            }
        }
        else {
            System.out.println("Invaild account type!");
        } 
    }
    public static String withdrawAmount(long id , double amount){                //to withdrawl amount
        
        if(findAccountType(id).equalsIgnoreCase("savings")){
            for(Savings savingsCustomer : SavingAccounts){
                if(savingsCustomer.accountNumber == id){
                    if(amount>0 && savingsCustomer.balance>=amount){
                    savingsCustomer.withdraw(amount);
                    savingsCustomer.calc();
                    savingsCustomer.transactions("Withdrawl", amount);
                    return "Done";
                    }else{
                        return "Not sufficiant balance";
                    }
                }
            }
        }
        else if(findAccountType(id).equalsIgnoreCase("current")){
            for( Current currentCustomer : CurrentAccounts){
                if(currentCustomer.accountNumber == id){
                    if(amount>0 && currentCustomer.balance>=amount){
                    currentCustomer.withdraw(amount);
                    currentCustomer.calc();
                    currentCustomer.transactions("Withdrawl", amount);
                    return "Done";
                    }else{
                        return "Not sufficiant balance";
                    }
                }
            }
        }
        else {
            System.out.println("Invaild account type!");
        } 
        return null;
    }
    
    public static void transferAmount(long fromAccountNo ,long toAccountNo , double amount){      //to transfer amount from one to another

        //withdraw amount from sender account and check if it returns 'Done' 
        
        if(withdrawAmount(fromAccountNo, amount).equalsIgnoreCase("Done")){
            //diposite amount in reciever account if and only if the amount is withdrawn from sender account
            depositAmount(toAccountNo, amount);
            System.out.println("Transaction successful.");
        
        }else{
            System.out.println("Transaction failed! verify if account numbers is correct or balance is sufficient!");
        }
    }
    public static void checkBalance(long id){                                                    //to check balance of specific account
        if(findAccountType(id).equalsIgnoreCase("savings")){
            for(Savings savingsCustomer : SavingAccounts){
                if(savingsCustomer.accountNumber == id){
                    System.out.println("Account "+savingsCustomer.accountNumber +" has balance : "+ savingsCustomer.balance);  
                }
            }
        }
        else if(findAccountType(id).equalsIgnoreCase("current")){
            for( Current currentCustomer : CurrentAccounts){
                if(currentCustomer.accountNumber == id){
                    System.out.println("Account "+currentCustomer.accountNumber +" has balance : "+ currentCustomer.balance);
                }
            }
        }
        else{
            System.out.println("Account not found!");
    }
    }
    
    public static void displayTransactions(long acnumber){
        System.out.printf("%-20s | %-20s | %-30s","Transaction Type","Transaction Amount","Transaction Date");
        System.out.println("");
        System.out.println("__________________________________________________________________________");
        if(findAccountType(acnumber).equalsIgnoreCase("savings")){
            for(Savings savingsCustomer: SavingAccounts){
                for(int i = 0 ; i < savingsCustomer.transactionType.size() ; i++){                                     // .size() to get length of ArrayList
                    System.out.printf("%-20s | %-20s | %-30s",savingsCustomer.transactionType.get(i),savingsCustomer.transactionAmount.get(i),savingsCustomer.transactionDate.get(i));
                    System.out.println();                                                                   // .get(index) to get elements assocated with index value in ArrayList
                }
                
            }
            System.out.println();
        }else if(findAccountType(acnumber).equalsIgnoreCase("current")){
            for(Current currentCustomer: CurrentAccounts){
                for(int i = 0 ; i < currentCustomer.transactionType.size() ; i++){
                    System.out.printf("%-20s | %-20s | %-30s",currentCustomer.transactionType.get(i),currentCustomer.transactionAmount.get(i),currentCustomer.transactionDate.get(i));
                    System.out.println();
                }
            }
            System.out.println();
        }
    }


}
class InvalidBalanceException extends Exception{                                                    //exception class , if balance entered less than 0
    public InvalidBalanceException(String massage){
        super();
        System.out.println(massage);
    }
}
class outOfRangeException extends Exception{                                                        //out of range exception 
    public outOfRangeException(String massage){
        super();
        System.out.println("Input out of range ! Try again");
    
}
}