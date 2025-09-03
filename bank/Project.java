package Java_project.bank;

import Java_project.bank.BankManagement;
import java.util.*;
import java.io.*;

//Using ArrayList since new objects can't be appended or added to a normal array of objects.
public class Project{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankManagement> Accounts = new ArrayList<>();
        int acNo;
        double amt;
        String acName;
        while (true) {
            System.out.println("1. Create Account");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. View/Check Balance");
            System.out.println("5. Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter Account Name, Initial Balance: ");
                    acName = sc.next();
                    amt = sc.nextDouble();
                    Accounts.add(new BankManagement(Accounts.size() + 1, acName, amt));
                    System.out.printf("Account created successfully with Account Number as %d\n", Accounts.size());
                    break;
                case 2:
                    System.out.println("Enter Account Number: ");
                    acNo = sc.nextInt();
                    if (acNo > Accounts.size() + 1) {
                        System.out.println("Invalid Account Number");
                        break;
                    }
                    System.out.println("Enter Withdrawal Amount: ");
                    amt = sc.nextDouble();
                    Accounts.get(acNo - 1).withdraw(amt);
                    break;
                case 3:
                    System.out.println("Enter Account Number: ");
                    acNo = sc.nextInt();
                    if (acNo > Accounts.size() + 1) {
                        System.out.println("Invalid Account Number");
                        break;
                    }

                    System.out.println("Enter Deposit Amount: ");
                    amt = sc.nextDouble();
                    Accounts.get(acNo - 1).deposit(amt);
                    break;
                case 4:
                    System.out.println("Enter Account Number: ");
                    acNo = sc.nextInt();
                    if (Accounts.size() + 1 < acNo) {
                        System.out.println("Invalid Account Number");
                        break;
                    }
                    Accounts.get(acNo - 1).viewBalance();
                    break;
                case 5:
                    try (BufferedWriter file = new BufferedWriter(new FileWriter("BankAccounts.txt"))) {
                        for (BankManagement account : Accounts) {
                            file.write("Account Number: " + account.getAcNo() + ", Account name: " + account.getAcName() + ", Account Balance: " + account.getBal());
                            file.newLine();
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }

                    System.out.println("The program is ended successfully");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}