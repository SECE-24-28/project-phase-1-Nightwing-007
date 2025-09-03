package Java_project.bank;
import java.util.*;

public class BankManagement{
    int acNo;
    String acName;
    double bal;

    public BankManagement(int acNo, String acName, double bal) {
        this.acNo = acNo;
        this.acName = acName;
        this.bal = bal;
    }

    public int getAcNo() {
        return acNo;
    }

    public void setAcNo(int acNo) {
        this.acNo = acNo;
    }

    public String getAcName() {
        return acName;
    }

    public void setAcName(String acName) {
        this.acName = acName;
    }

    public double getBal() {
        return bal;
    }

    public void setBal(double bal) {
        this.bal = bal;
    }

    public void deposit(double amt){
        bal += amt;
        System.out.printf("Deposit of %f is successful\n", amt);
    }

    public void withdraw(double amt){
        if(bal < amt){
            System.out.printf("%f is the current balance, hence Insufficient balance\n", bal);
            return;
        }
        bal -= amt;
        System.out.printf("Withdrawal of %f is successful\n", amt);
    }

    public void viewBalance(){
        System.out.printf("The current balance is %f\n", bal);
    }
}