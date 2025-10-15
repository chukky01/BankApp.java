// Import statements - bring in Java libraries
import java.nio.channels.Pipe.SourceChannel;  // (Not used in this code - can be removed)
import java.util.Scanner;                      // For reading user input from keyboard


// Main class that creates and runs the Banking Application
public class App {

    // Static Scanner object - shared across all methods in the class
    // Declared as static so it can be accessed by all static methods
    static Scanner scanner = new Scanner(System.in);
    
    // Main method - entry point where the program starts executing
    public static void main(String[] args) throws Exception {
        
        // ===== INITIALIZE PROGRAM VARIABLES =====
        double balance = 0;        // Store user's account balance (starts at $0)
        boolean isRunning = true;  // Flag to control the main loop (true = keep running)
        int choice;                // Store user's menu selection (1-4)

        // ===== MAIN PROGRAM LOOP =====
        // Keeps running until user chooses to exit (option 4)
        while(isRunning){
            // Display the main menu to the user
            System.out.println("******************");
            System.out.println("Paul's Banking App");
            System.out.println("******************");
            System.out.println("1. Show Balance");    // View current balance
            System.out.println("2. Deposit");         // Add money to account
            System.out.println("3. Withdraw");        // Remove money from account
            System.out.println("4. EXIT");            // Quit the program
            System.out.println("******************");

            // Get user's menu choice
            System.out.print("Enter your choice (1 - 4): ");
            choice = scanner.nextInt();  // Read integer input from user

            // ===== PROCESS USER'S CHOICE =====
            // Switch statement with arrow syntax (Java 14+) for cleaner code
            switch(choice){
                // Case 1: Show current balance
                case 1 -> showBalance(balance);
                
                // Case 2: Deposit money
                // Call deposit() method which returns amount deposited
                // Add that amount to current balance
                case 2 -> balance = balance + deposit();
                
                // Case 3: Withdraw money
                // Call withdraw() method which returns amount withdrawn
                // Add that amount to balance (withdraw returns negative value or 0)
                case 3 -> balance = balance + withdraw(balance);
                
                // Case 4: Exit program
                // Set isRunning to false, which will end the while loop
                case 4 -> isRunning = false;
                
                // Default: Handle invalid input
                // If user enters anything other than 1-4
                default -> System.out.println("INVALID CHOICE");
            }
        }

        // ===== PROGRAM EXIT MESSAGE =====
        // This runs after the loop ends (when user chooses option 4)
        System.out.println("Thank you for banking with us. Come again soon.");

        // Close the scanner to free up system resources
        scanner.close();
    }

    // ===== METHOD: DISPLAY CURRENT BALANCE =====
    // Takes the current balance as parameter and displays it formatted
    static void showBalance(double balance){
        System.out.println("******************");
        // printf formats the number with 2 decimal places (e.g., $123.45)
        // %.2f means "floating-point number with 2 decimal places"
        System.out.printf("$%.2f\n", balance);
    }

    // ===== METHOD: HANDLE DEPOSIT TRANSACTION =====
    // Returns the amount to be added to the balance
    // Returns 0 if deposit is invalid
    static double deposit(){
        double amount;  // Variable to store deposit amount

        // Prompt user for deposit amount
        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();  // Read decimal number from user
        
        // ===== VALIDATE DEPOSIT AMOUNT =====
        // Check if amount is negative (invalid deposit)
        if(amount < 0){
            System.out.println("Amount cannot be negative");
            return 0;  // Return 0 so balance doesn't change
        } else{
            return amount;  // Return valid deposit amount to add to balance
        }
    }

    // ===== METHOD: HANDLE WITHDRAWAL TRANSACTION =====
    // Takes current balance as parameter to check if withdrawal is possible
    // Returns the amount to be subtracted from balance (as negative value)
    // Returns 0 if withdrawal is invalid
    static double withdraw(double balance){

        double amount;  // Variable to store withdrawal amount

        // Prompt user for withdrawal amount
        System.out.print("Enter amout to be withdrawn: ");  // Note: typo "amout" should be "amount"
        amount = scanner.nextDouble();  // Read decimal number from user

        // ===== VALIDATE WITHDRAWAL AMOUNT =====
        
        // Check if withdrawal exceeds current balance (insufficient funds)
        if(amount > balance){
            System.out.println("INSUFFICIENT FUNDS");
            return 0;  // Return 0 so balance doesn't change
        } 
        // Check if amount is negative (invalid withdrawal)
        else if (amount < 0){
            System.out.println("Amount can't be negative");
            return 0;  // Return 0 so balance doesn't change
        } 
        // Valid withdrawal - return the amount to subtract from balance
        else{
            return amount;  // Return positive amount (subtracted in main method)
        }
    }
}
```

## **Program Flow Summary:**

1. **Initialization**: Set balance to $0, create menu loop
2. **Display Menu**: Show 4 options to user
3. **Get Choice**: Read user's selection (1-4)
4. **Process Choice**:
   - Option 1: Display current balance
   - Option 2: Deposit money (validates amount, adds to balance)
   - Option 3: Withdraw money (validates amount and funds, subtracts from balance)
   - Option 4: Exit program
5. **Repeat**: Loop back to menu until user exits
6. **Cleanup**: Display goodbye message and close scanner

## **Example Run:**
```
******************
Paul's Banking App
******************
1. Show Balance
2. Deposit
3. Withdraw
4. EXIT
******************
Enter your choice (1 - 4): 2
Enter an amount to be deposited: 100
Enter your choice (1 - 4): 1
******************
$100.00
Enter your choice (1 - 4): 3
Enter amout to be withdrawn: 30
Enter your choice (1 - 4): 1
******************
$70.00
Enter your choice (1 - 4): 4
Thank you for banking with us. Come again soon.
