package bankapp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BankAccountSystem{

    public static void start(){

    String name = null;
    int accNumber = 0;
    int pin = 0;
    double depositAmount = 0.0;
    double withdrawAmount = 0.0;
    int withdrawpin = 0;
    int balPin = 0;
    int oldPin = 0;
    int newPin = 0;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Welcome to Your APANA BANK " + "\n");

        System.out.println("Enter Account Holder Name : ");
        try{
             name = br.readLine();
        }catch(IOException e){ }


        System.out.println("Enter a Account Number : " );
        try{

            accNumber = Integer.parseInt(br.readLine());
        }catch(IOException e){ }

        System.out.println("Create a 4-digit PIN : ");
        try{
             pin = Integer.parseInt(br.readLine());
        }catch(IOException e){ }

        BankAccount account = new BankAccount(name,accNumber,pin);

        byte choice = 06;

        do{

            System.out.println("\n----------Menu----------");
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4.Change PIN");
            System.out.println("5 Statement");
            System.out.println("6.Exit");
            
            System.out.println("Enter Your Choice : " );
            try{
                choice = Byte.parseByte(br.readLine());
            }catch(IOException e ){ }

            switch(choice){

                case 1: 
                        System.out.print("Enter Amount to Deposit : ");
                        try{

                            depositAmount = Double.parseDouble(br.readLine());

                        }catch(IOException e){ }

                        account.deposit(depositAmount);
                        break;
                
                case 2: 
                        System.out.print("Enter Amount to Withdraw : " );
                        try{
                             withdrawAmount = Double.parseDouble(br.readLine());
                        }catch(IOException e){ }

                        System.out.print("Enter PIN : ");
                        try{
                            withdrawpin = Integer.parseInt(br.readLine());
                        }catch(IOException e){ }

                        account.withdraw(withdrawAmount,withdrawpin);
                        break;
                
                case 3: 

                        System.out.print("Enter PIN : ");
                        try{
                             balPin = Integer.parseInt(br.readLine());
                        }catch(IOException e){ }

                        account.checkBalance(balPin);

                        break;
                
                case 4: 
                        System.out.print("Enter a Old PIN : ");
                        try{
                              oldPin = Integer.parseInt(br.readLine());
                        }catch(IOException e){ }

                        System.out.print("Enter New PIN : ");
                        try{

                              newPin = Integer.parseInt(br.readLine());
                        }catch(IOException e){ }

                        account.changePin(oldPin,newPin);

                        break;
                
                case 5: 
                        account.showStatement();
                        break;

                case 6: 

                        System.out.println("Thank you for Banking With APNA BANK!.");
                        account.showAccountDetails();
                        break;
                
                default:

                            System.out.println("Invalid Choice , Please Try Again!"); 


              }
        
        }while(choice !=6);
    }
}