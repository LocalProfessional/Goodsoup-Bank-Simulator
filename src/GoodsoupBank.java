// COSC 1437 Course Project
//
// Goodsoup Bank Simulator
//
// Created by Ahmad Saleh on 11/12/2025
import java.util.*;
import java.time.*;
import java.time.temporal.WeekFields;
public class GoodsoupBank 
{
    static String Green = "\033[32;1m";
    static String Default = "\033[0m";
    public static void main(String[] args) throws Exception 
    {
        ClrScreen();

         ArrayList<CheckingAccount> Accounts = new ArrayList<>();
         
            Accounts.add(new CheckingAccount("Saleh", "Alaa", "a@gmail.com", 100000.0));
            Accounts.add(new CheckingAccount("Euler", "Leonhard", "euler@outlook.com", 27182.80));
            Accounts.add(new CheckingAccount("Star", "Patrick", "pat@bbottom.com", 3.0));
            Accounts.add(new CheckingAccount("Kirk", "David", "misterkirk@dcccd.edu", 10000.0));
            Accounts.add(new CheckingAccount("Hul", "Olivia", "madamepresident@whitehouse.gov", 592800.0));

        ArrayList<LoanAccount> LoanAccounts = new ArrayList<>();
            LoanAccounts.add(new LoanAccount("Trump", "Donald", "info@donaldtrump.com", 1000000.0));
            LoanAccounts.add(new LoanAccount("Floyd", "John", "floyd_john@outlook.com", 400000.0));
            LoanAccounts.add(new LoanAccount("Werbenjägermanjensen", "Smitty", "numberone@bbottom.com", 99.0));
            LoanAccounts.add(new LoanAccount("Saleh", "Nora", "ns4@collin.edu",2.0));
            LoanAccounts.add(new LoanAccount("Beckman", "Benn", "bbeckman@outlook.com", 234567.89));
         
       Scanner input = new Scanner(System.in);
       short Choice = 0;
       System.out.println("Thank you for choosing Bank of Goodsoup");
       do 
       {
            System.out.println("How can we help you?");
            System.out.println("\n(1) Bank Info");
            System.out.println("(2) Print all Checking accounts");
            System.out.println("(3) Make a Deposit");
            System.out.println("(4) Make a withdrawal");
            System.out.println("(5) Print all Loan accounts");
            System.out.println("(6) Take out a loan");
            System.out.println("(7) Make a payment");
            System.out.println("(8) Soup of the day");
            System.out.println("(9) Exit");
            System.out.print("\nEnter your choice: ");

            while (true) 
                {
                    try
                    {
                        Choice = input.nextShort();

                        if (Choice >= 1 && Choice <=9)
                        {
                            break;
                        }

                        System.out.println("Please enter a number from 1 to 9: ");
                    }
                    catch (InputMismatchException e) 
                    {
                        System.out.println("Invalid input. Please enter a number from 1 to 9: ");
                        input.nextLine();
                    }
                }

            switch (Choice) 
            {
                // Bank Info
                case 1 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Bank Info ====================" + Default);
                    System.out.println("The current total bank balance is " + Customer.BankBalance);
                    if (Accounts.size() == 1)
                    {
                        System.out.println("There is only 1 account open");
                    }
                    else if (Accounts.isEmpty())
                    {
                        System.out.println("There are no accounts open");
                    }
                    else
                    {
                        System.out.println("Number of checking accounts: " + Accounts.size());
                        System.out.println("Number of loans open: " + LoanAccounts.size());
                        System.out.println("Customers on record: " + Customer.NumberCustomers);
                    }
                    System.out.println();
                    System.out.println(Green + "==================================================" + Default);
                }
                // Print all accounts
                case 2 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Checking Accounts  ====================" + Default);
                    System.out.println("RecNum\tLast\tFirst\tBalance\tTransactions");
                    for (int idx = 0; idx < Accounts.size(); idx ++)
                    {
                        System.out.println(idx + "\t" + Accounts.get(idx).LName + "\t" + Accounts.get(idx).FName + "\t" + Accounts.get(idx).GetCheckingBalance() + "\t" + Accounts.get(idx).CustomerTransactions);
                    }
                    System.out.println(Green + "==================================================" + Default);
                }
                // Deposit
                case 3 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Deposit ====================" + Default);
                    System.out.print("\nEnter your account number: ");
                    int RecNum = input.nextInt();

                    if (RecNum < 0 || RecNum >= Accounts.size())
                    {
                        System.out.println(
                            "Invalid account number. Enter a number from 0 to " + (Accounts.size() - 1) + "."
                        );
                        break; // Return to main menu
                    }

                    System.out.print("\nEnter an amount to deposit: ");
                    double Amount = input.nextDouble();

                    if (Amount <= 0)
                    {
                        System.out.println("Deposit amount must be greater than zero.");
                        break; // Return to main menu
                    }

                    Accounts.get(RecNum).Deposit(Amount);
                    System.out.println("\nDepositing " + Amount + " to account number " + RecNum);
                    System.out.print("\nYour new balance is " + Accounts.get(RecNum).GetCheckingBalance() + "\n");
                    System.out.println(Green + "==================================================" + Default);
                    System.out.println();
                }
                // Withdrawal
                case 4 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Withdrawal ====================" + Default);
                    System.out.print("\nEnter your account number: ");
                    int RecNum = input.nextInt();

                    if (RecNum < 0 || RecNum >= Accounts.size())
                    {
                        System.out.println(
                            "Invalid account number. Enter a number from 0 to " + (Accounts.size() - 1) + "."
                        );
                        break; // Return to main menu
                    }

                    System.out.print("\nEnter an amount to withdraw: ");
                    double Amount = input.nextDouble();

                    if (Amount <= 0)
                    {
                        System.out.println("Withdrawal amount must be greater than zero.");
                        break; // Return to main menu
                    }

                    Accounts.get(RecNum).Withdraw(Amount);
                    System.out.print("\nWithdrawing " + Amount + " from account number " + RecNum);
                    System.out.print("\nYour remaining balance is " + Accounts.get(RecNum).GetCheckingBalance());
                    System.out.println();
                    System.out.println(Green + "==================================================" + Default);
                    System.out.println();
                }
                // All loans
                case 5 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Loan Info ====================" + Default);
                    System.out.println("RecNum\tLast\tFirst\tBalance\tTransactions");
                    for (int idx = 0; idx < LoanAccounts.size(); idx++)
                    {
                        System.out.println(idx + "\t" + LoanAccounts.get(idx).LName + "\t" + LoanAccounts.get(idx).FName + "\t" + LoanAccounts.get(idx).GetLoanBalance() + "\t" + LoanAccounts.get(idx).CustomerTransactions);
                    }
                    System.out.println(Green + "==================================================" + Default);

                }
                // Take out a loan
                case 6 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Financing ====================" + Default);
                    System.out.print("\nEnter your record number: ");
                    int RecNum = input.nextInt();

                    if (RecNum < 0 || RecNum >= LoanAccounts.size())
                    {
                        System.out.println(
                            "Invalid account number. Enter a number from 0 to " + (LoanAccounts.size() - 1) + "."
                        );
                        break; // Return to main menu
                    }

                    System.out.println("How much money will you need?\nEnter here: ");
                    double Amount = input.nextDouble();

                    if (Amount <= 0)
                    {
                        System.out.println("Loan amount must be greater than zero.");
                        break; // Return to main menu
                    }

                    LoanAccounts.get(RecNum).MakeLoan(Amount);
                    System.out.println("You've been approved for a loan of " + Amount);
                    System.out.println("Your current balance is " + LoanAccounts.get(RecNum).GetLoanBalance());
                    System.out.println();
                    System.out.println(Green + "==================================================" + Default);

                }
                // Make a payment
                case 7 -> {
                    ClrScreen();
                    System.out.println(Green + "==================== Financing ====================" + Default);
                    System.out.print("Enter your record number: ");
                    int RecNum = input.nextInt();

                    if (RecNum < 0 || RecNum >= LoanAccounts.size())
                    {
                        System.out.println(
                            "Invalid account number. Enter a number from 0 to " + (LoanAccounts.size() - 1) + "."
                        );
                        break; // Return to main menu
                    }

                    System.out.print("\nEnter the amount of your payment: ");
                    double Amount = input.nextDouble();

                    if (Amount <= 0)
                    {
                        System.out.println("Payment amount must be greater than zero.");
                        break; // Return to main menu
                    }

                    LoanAccounts.get(RecNum).MakePayment(Amount);
                    System.out.println("Your payment of " + Amount + " was sucessful.");
                    System.out.println("Your remaining balance is " + LoanAccounts.get(RecNum).GetLoanBalance());
                    System.out.println(Green + "==================================================" + Default);
                }
                // soup
                case 8 -> {

                    SoupOfTheDay(); // Wrote this for fun. Ironically, it's the longest method of the whole program.
                }
            }
       } while (Choice != 9);
       
       input.close();
       System.out.println("Have a great day!");
       return;
    }
    public static void ClrScreen() // This method clears the screen
    {
        System.out.print("\033[2J\033[1;1H");
    }
    public static void SoupOfTheDay() // Having fun with my soup themed bank
    {
        ClrScreen();
        // Getting todays date & the day of the week
        LocalDate Date = LocalDate.now();
        DayOfWeek Day = Date.getDayOfWeek();
        // Monday through Sunday = 0 through 6
        int DayIndex = Day.getValue() - 1;
        // Determining if we are in Week 1 or Week 2 of the rotation. Restaurants with a "thing of the day" often have a biweekly rotation. 
        WeekFields WF = WeekFields.of(Locale.getDefault());
        int WeekOfYear = Date.get(WF.weekOfWeekBasedYear());
        int WeekIndex = (WeekOfYear % 2 == 1) ? 0 : 1; // If we are in week 1, set WeekIndex to 0. Otherwise, set to 1.
        int Rotation = WeekIndex * 7 + DayIndex;
        String[] SoupNames = {
        // Week 1
        "Classic Chicken Noodle",    // Monday
        "Tomato Basil",              // Tuesday
        "Beef and Barley",           // Wednesday
        "Cream of Mushroom",         // Thursday
        "New England Clam Chowder",  // Friday
        "Lentil and Vegetable",      // Saturday
        "Tortilla Soup",             // Sunday
        // Week 2
        "Minestrone",                // Monday
        "Butternut Squash",          // Tuesday
        "Split Pea with Ham",        // Wednesday
        "Thai Coconut Chicken (Tom Kha Gai)", // Thursday
        "Seafood Chowder",           // Friday
        "Black Bean Soup",           // Saturday
        "French Onion"               // Sunday
        };
        String[] SoupDescriptions = {
        // Week 1
        "A clear poultry broth with mirepoix, egg noodles, and shredded chicken.",
        "A smooth purée of roasted tomatoes, garlic, and basil finished with cream.",
        "A hearty soup with braised beef, pearl barley, carrots, and celery.",
        "A blended soup featuring sautéed mushrooms, onions, and thyme in a velouté base.",
        "A rich, cream-based chowder with clams and potatoes.",
        "A plant-based option featuring brown lentils, spinach, tomatoes, and aromatics.",
        "A Southwestern broth with chicken, roasted peppers, tomatoes, and crisp tortilla strips.",
        // Week 2
        "A vegetable-forward Italian soup with beans, pasta, and tomatoes.",
        "A purée of roasted squash, onions, nutmeg, and stock with a smooth texture.",
        "A thick green split pea base with smoked ham hock, carrots, and celery.",
        "A fragrant coconut-milk soup with lemongrass, lime, galangal, and chicken.",
        "A cream soup with mixed white fish, shellfish, potatoes, and herbs.",
        "A slow-simmered black bean base with cumin, onions, and optional chorizo.",
        "A caramelized onion soup with beef stock served with toasted baguette and cheese."
    };

    String TodaysSoup = SoupNames[Rotation];
    String TodaysDescription = SoupDescriptions[Rotation];
    System.out.println(Green + "==================== Soup of the Day ====================" + Default);
    System.out.println("Today is " + Day + ", " + Date);
    System.out.println();
    System.out.println("Today's soup is: " + TodaysSoup);
    System.out.println(TodaysDescription);
    System.out.println(Green + "=========================================================" + Default);
    System.out.println();
    }
}
class Customer
{
    String FName, LName, Email;
    int CustomerTransactions;
    static double BankBalance = 10000000;
    static int NumberCustomers;

}

class CheckingAccount extends Customer
{
    private double CheckingBalance;
    CheckingAccount(String LastName, String FirstName, String CustEmail, double OpeningDeposit) // constructor
    {
        LName = LastName;
        FName = FirstName;
        Email = CustEmail;
        CheckingBalance = OpeningDeposit;
        BankBalance += OpeningDeposit;
        NumberCustomers++;
    }

    void Withdraw (double Amount)
    {
        if (Amount > CheckingBalance)
        {
            System.out.println("Overdraft fee applies");
            CheckingBalance -= 25;
        }
        CheckingBalance -= Amount;
        BankBalance -= Amount;
        CustomerTransactions++;
    }
    void Deposit(double Amount)
    {
        CheckingBalance += Amount;
        BankBalance += Amount;
        CustomerTransactions++;
    }
    double GetCheckingBalance()
    {
        return CheckingBalance;
    }
}

class LoanAccount extends Customer
{
    private double LoanBalance;
    LoanAccount(String LastName, String FirstName, String CustEmail, double OpeningLoan) // constructor
    {
        LName = LastName;
        FName = FirstName;
        Email = CustEmail;
        LoanBalance = (OpeningLoan * 1.25);
        BankBalance -= OpeningLoan;
        NumberCustomers++;
    }

    double GetLoanBalance()
    {
        return LoanBalance;
    }
    void MakeLoan(double Amount)
    {
        LoanBalance += (Amount * 1.25);
        BankBalance -= Amount;
        CustomerTransactions++;
    }
    void MakePayment(double Amount)
    {
        LoanBalance -= Amount;
        BankBalance += Amount;
        CustomerTransactions++;
        if (LoanBalance <= 0)
        {
            System.out.println("Your loan balance is paid off! Thanks for choosing Bank of Goodsoup.");
        }
    }

}

