package bankapp;

/**
 * Main entry point for the console Bank application. It creates an
 * AccountSystem instance and starts the interactive menu.
 */
public class Main{

    /**
     * Start the banking console UI.
     * @param args command-line args (not used)
     * @throws Exception if there is an error reading input
     */
    public static void main(String[]args)throws Exception{
        // Program starts here: make the account system and run it
        AccountSystem acc = new AccountSystem();
        acc.start();
    }
}