package bankapp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashMap;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class AccountSystem {

    // Store all accounts in memory.
    // Key: account number -> Value: ATMOperations object
    // (This keeps all customer accounts while program runs.)
    private static HashMap<Integer, ATMOperations> accounts = new HashMap<>();

    /**
     * Load serialized accounts from `data.txt` into the `accounts` map.
     * If the file is missing or deserialization fails, the method starts with
     * an empty accounts map (first run scenario).
     */
    // Try to read saved accounts from the file. If file not found,
    // we just start with an empty list of accounts.
    public void loadData() {
        try {
            FileInputStream fis = new FileInputStream("data.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);

            // Read the saved HashMap from file and put it into `accounts`.
            // After this, the program knows about previously created accounts.
            accounts = (HashMap<Integer, ATMOperations>) ois.readObject();

            ois.close();
            fis.close();
            System.out.println("Accounts loaded successfully!");

        } catch (Exception e) {
            // No data found or unable to read: begin with empty accounts
            System.out.println("No previous data found. Starting fresh.");
        }
    }

    /**
     * Persist the `accounts` map to `data.txt` using Java serialization.
     * This is called after operations that modify account state.
     */
    // Save the in-memory accounts map to disk so data is kept between runs.
    public static void saveData() {
        try {
            FileOutputStream fos = new FileOutputStream("data.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            // Write all accounts to the file so they can be loaded later.
            oos.writeObject(accounts);

            oos.close();
            fos.close();

            System.out.println("Data saved!");

        } catch (Exception e) {
            // Print a short error message on failure to persist data
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    
    /**
     * Entry point to the console-based UI. Loads saved data and presents
     * a simple main menu where the user can create accounts or login.
     *
     * input reading/parsing
     */
    // Start the simple text menu for the bank. Users can create accounts
    // or login to use ATM features. This method runs until the user exits.
    public void start() throws Exception {

        // Load saved accounts from the file (if any exist).
        loadData();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("\nWelcome to Your Bank\n");

        byte mainChoice;

        do {
            System.out.println("\n--- BANK MAIN MENU ---");
            System.out.println("1. Create New Account");
            System.out.println("2. Login to Existing Account");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            // Read the user's menu choice (as a number)
            mainChoice = Byte.parseByte(br.readLine());

            switch (mainChoice) {
                case 1:
                    // Ask the user questions and make a new account
                    createAccount(br);
                    break;

                case 2:
                    // Let an existing user login and use ATM features
                    login(br);
                    break;

                case 3:
                    // Exit the program loop
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (mainChoice != 3);
    }

    /**
     * Create a new bank account by reading details from the provided
     * `BufferedReader` input stream.
     *
     * Steps:
     * - Read holder name
     * - Select account type (Saving/Current/Salary)
     * - Choose a unique account number
     * - Set a numeric PIN
     * - Persist the new account
     *
     * BufferedReader connected to System.in
     *  if input parsing fails
     */
    public void createAccount(BufferedReader br) throws Exception {

        System.out.println("\n ---- Create Account ------");

        // 1) Ask for the name of the account owner
        System.out.print("Enter Account Holder Name: ");
        String name = br.readLine();

        // 2) Let user pick account type
        System.out.println("Account Type: \n1. Saving \n2. Current \n3. Salary");
        System.out.print("Choose type: ");
        byte typeChoice = Byte.parseByte(br.readLine());

        String accType;

        switch (typeChoice) {
            case 1:
                accType = "Saving";
                break;
            case 2:
                accType = "Current";
                break;
            case 3:
                accType = "Salary";
                break;
            default:
                // If user types something else, use 'Saving' as a safe default
                accType = "Saving";
        }

        int accNo;

        // 3) Pick an account number that is not used yet
        while (true) {
            System.out.print("Enter New Account Number: ");
            accNo = Integer.parseInt(br.readLine());

            if (accounts.containsKey(accNo)) {
                // Ask for a different number if this one is taken
                System.out.println("Account already exists! Try again.");
            } else {
                break;
            }
        }

        // 4) Set a numeric PIN for the account
        System.out.print("Create PIN: ");
        short pin = Short.parseShort(br.readLine());

        // 5) Make the account object and put it into our map
        ATMOperations atm = new ATMOperations(name, accType, accNo, pin);

        accounts.put(accNo, atm);

        // 6) Save the updated accounts to the file so they are not lost
        saveData();

        System.out.println("Account Created Successfully!");
    }

    /**
     * Attempt to login to an existing account by verifying account number
     * and PIN. If successful, present the ATM operations menu.
     */
    private void login(BufferedReader br) throws IOException {
        // Ask for account number
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(br.readLine());

        // If the account number is not known, stop here
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }

        // Get the account data
        ATMOperations atm = accounts.get(accNo);

        // Verify PIN before allowing access
        System.out.print("Enter PIN: ");
        short pin = Short.parseShort(br.readLine());

        if (!atm.verifyPin(pin)) {
            System.out.println("Invalid PIN!");
            return;
        }

        // If PIN is correct, show the ATM menu for this account
        runOperations(br, atm);
    }

    /**
     * Present ATM-specific operations for an authenticated account.
     * Available operations include deposit, withdraw, balance check,
     * PIN change and viewing account data. After any state-changing
     * operation, the data is saved to disk.
     */
    private void runOperations(BufferedReader br, ATMOperations atm) throws IOException {

        byte choice;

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
                    // 1) Deposit: ask for amount and add to balance
                    System.out.print("Enter Amount: ");
                    atm.deposite(Double.parseDouble(br.readLine()));
                    // Save after a change
                    saveData();
                    break;

                case 2:
                    // 2) Withdraw: ask for amount and PIN, then subtract if allowed
                    System.out.print("Enter Amount: ");
                    double w = Double.parseDouble(br.readLine());
                    System.out.print("Enter PIN: ");
                    short p = Short.parseShort(br.readLine());
                    atm.Withdraw(w, p);
                    saveData();
                    break;

                case 3:
                    // 3) Check balance: require PIN then print balance
                    System.out.print("Enter PIN: ");
                    atm.CheckBalance(Short.parseShort(br.readLine()));
                    break;

                case 4:
                    // 4) Change PIN: verify old PIN then set new one
                    System.out.print("Old PIN: ");
                    short oldP = Short.parseShort(br.readLine());
                    System.out.print("New PIN: ");
                    short newP = Short.parseShort(br.readLine());
                    atm.changePin(oldP, newP);
                    saveData();
                    break;

                case 5:
                    // 5) View account details in a simple table format
                    atm.viewData();
                    break;
                // 6 will exit the loop and return to main menu
            }

        } while (choice != 6);
    }

}
