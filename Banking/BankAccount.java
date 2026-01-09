package bankapp;
import java.util.ArrayList;
public class BankAccount{

    private String holderName;
    private int accountNumber;
    private int pin;
    private double balance;
    private ArrayList<String> transactions;


    public BankAccount(String holderName,int accountNumber,int pin){

        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.pin = pin;

        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public boolean verifyPin(int pin){

        return (this.pin == pin);
    }

    public void deposit(double amount){

        if(amount > 0){
            balance += amount;
            transactions.add("Deposited Rs. " + " " + amount +" " + "Balance Rs." + " " + balance);
            System.out.println("Amount Deposited Successfully!");
        }else{

            System.out.println("Invali Amount!");
        }

    }

    public void withdraw(double amount, int enterdPin){

        if(amount > 0){

            balance -= amount;
           transactions.add("Withdrew Rs. " + " " + amount + " " + "Balance Rs. " + " " + balance);
            System.out.println("Withdrew Successfull!");
        }else{

            System.out.println("Insufficient Balance!");
        }
    }


    public void checkBalance(int enterdPin){

        if(verifyPin(enterdPin)){
            System.out.println("Current Balance : " + " " + balance);
        }else{

            System.out.println("Incorrect Pin");
        }
    }


    public void changePin(int oldPin , int newPin){

        if(verifyPin(oldPin)){

            this.pin = newPin;
            transactions.add("Pin Changed Successfully.");
            System.out.println("Pin Chenged Successfully.");
        }else{

            System.out.println("Incorrect Old Pin.");
        }
    }

    public void showStatement(){

        System.out.println(" Statement : ");
        if(transactions.isEmpty()){
            System.out.println("No Transaction!");
        }else{

            for(String t : transactions){
                System.out.println(" . " + t);
            }
        }
    }

    public void showAccountDetails(){

        System.out.println("---------- Account Details ----------");
        System.out.println("Holder Name : " + " " + holderName);
        System.out.println("Account Number : " + " " + accountNumber);
        System.out.println("Current Balance Rs. : " + " " + balance);
        System.out.println("-----------------------------------------");
    }


}