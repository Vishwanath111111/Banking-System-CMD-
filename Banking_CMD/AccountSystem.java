

package bankapp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;


public class AccountSystem{
private static HashMap<Integer, ATMOperations> accounts = new HashMap<>();

    public void start()throws Exception{

        String name = null;
        int accNumber = 0;
        int pin = 0;
        byte chose = 0;
        double depositeAmount = 0.0;
        double withdrawAmount = 0.0;
        short PIN = 0;
        short oldPin = 0;
        short newPin = 0;
        String accType = null;


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("\n WelCome to Your Bank " + "\n");

        byte mainChoice = 0;

        do {
        System.out.println("\n--- BANK MAIN MENU ---");
        System.out.println("1. Create New Account");
        System.out.println("2. Login to Existing Account");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");

        mainChoice = Byte.parseByte(br.readLine());

        switch (mainChoice) {
            case 1:
                createAccount(br);
                break;

            case 2:
                login(br);
                break;

            case 3:
                System.out.println("Goodbye!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

    } while (mainChoice != 3);
}

    public void show(String msg){
        System.out.println(msg);
    }

//Create Multiple account method.

    public void createAccount(BufferedReader br)throws Exception{

        System.out.println("\n ---- Create Account ------");

        System.out.print("Enter a Name Account Holder : ");
        String name = br.readLine();

        System.out.println("Account Type : \n 1.Saving \n 2.Current \n 3.Salary \n");
        byte typeChoice = Byte.parseByte(br.readLine());

        String accType = "";
        
        switch(typeChoice){

            case 1 : 
                accType = "Saving";
                break;
            case 2 : 
                accType = "Current";
                break; 
            case 3 : 
                accType = "Salary";
                break; 

            default :
                 accType = "Saving";
        }

        System.out.print("Enter New Account Number: ");
        int accNo = Integer.parseInt(br.readLine());

        if(accounts.containsKey(accNo)){
          System.out.println("Account already exists!");   
        }

        System.out.print("Create PIN: ");
        short pin = Short.parseShort(br.readLine());

        ATMOperations atm = new ATMOperations(name, accType, accNo, pin);
        accounts.put(accNo, atm);

        System.out.println("Account Created Successfully!");

    }

    //Login method
    private void login(BufferedReader br) throws IOException {
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(br.readLine());

        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }

        ATMOperations atm = accounts.get(accNo);

        System.out.print("Enter PIN: ");
        short pin = Short.parseShort(br.readLine());

        if (!atm.verifyPin(pin)) {
            System.out.println("Invalid PIN!");
            return;
        }   

        runOperations(br, atm);
    }

    private void runOperations(BufferedReader br, ATMOperations atm) throws IOException {

    byte choice = 0;

    do {
        System.out.println("\n--- ATM MENU ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Change PIN");
        System.out.println("5. View Account Data");
        System.out.println("6. Logout");

        System.out.print("Enter choice: ");
        choice = Byte.parseByte(br.readLine());

        switch (choice) {
            case 1:
                System.out.print("Enter Amount: ");
                atm.deposite(Double.parseDouble(br.readLine()));
                break;

            case 2:
                System.out.print("Enter Amount: ");
                double w = Double.parseDouble(br.readLine());
                System.out.print("Enter PIN: ");
                short p = Short.parseShort(br.readLine());
                atm.Withdraw(w, p);
                break;

            case 3:
                System.out.print("Enter PIN: ");
                atm.CheckBalance(Short.parseShort(br.readLine()));
                break;

            case 4:
                System.out.print("Old PIN: ");
                short oldP = Short.parseShort(br.readLine());
                System.out.print("New PIN: ");
                short newP = Short.parseShort(br.readLine());
                atm.changePin(oldP, newP);
                break;

            case 5:
                atm.viewData();
                break;
        }

    } while (choice != 6);
}


}