import java.util.*;

public class ATM {

    static boolean validate(int balance,int amount){
        return amount<=balance;
    }

    static int withdraw(int balance,int amount){
        return balance-amount;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int balance=sc.nextInt();
        int amount=sc.nextInt();

        if(validate(balance,amount))
            System.out.println("Remaining Balance = "+withdraw(balance,amount));
        else
            System.out.println("Insufficient Balance");
    }
}
