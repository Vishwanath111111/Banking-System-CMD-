
package bankapp;

import java.util.HashMap;
public class ATMOperations{

    private String name;
    private int accNumber;
    private String accType;
    private short PIN;
    private double balance;
    private static HashMap<Integer, ATMOperations> data = new HashMap<>();

    ATMOperations(String name,String accType, int accNumber, short PIN){

        this.name = name;
        this.accType = accType;
        this.accNumber = accNumber;
        this.PIN = PIN;

        data.put(accNumber,this);

    }

    public boolean verifyPin(short PIN){
        return(this.PIN == PIN);
    }

    //Deposite MEthod
    
    public void deposite(double amount){

        if(amount > 100){

            balance += amount;
            System.out.println("Amount Successfully Deposited : " + " " + amount + " " + "Balance Rs. " + " " + balance);

        }else{
            System.out.println("Please Enter amount above 100 or 100 !");
        }


    }


    //Withdraw Method.

    public void Withdraw(double amount,short pin){

        if(amount >= 100 && amount <= balance){

            balance -= amount;

            System.out.println("Withdraw SuccessFull ! \n" + " Current Balance : " + balance);
        }else{

            System.out.println("Insufficient balance.");
        }
    }

    //CheckBalance Method.

    public void CheckBalance(short pin){

        if(verifyPin(pin)){

            System.out.println("Current Balance : " + ' ' + balance);

        }else{
            System.out.println("Incorrect PIN");
        }
    }

    //Change PIN

    public void changePin(short oldPIN,short newPin){

        if(verifyPin(oldPIN)){

            this.PIN = newPin;
            System.out.println("Pin changed Successfully! ");
        }else{
            
            System.out.println("Incorrect PIN");
        }
    }

    //View Method.

 public void viewData() {
    System.out.println("-------------------------------------------------------------");
    System.out.printf("| %-12s | %-15s | %-10s |\n",
            "Account No", "Holder Name", "Balance");
    System.out.println("-------------------------------------------------------------");

    for (Integer key : data.keySet()) {

        ATMOperations acc = data.get(key);

        System.out.printf("| %-12d | %-15s | %-10.2f |\n",
                acc.accNumber,     // integer
                acc.name,          // string
                acc.balance        // double
        );

        System.out.println("-------------------------------------------------------------");
    }
}



}