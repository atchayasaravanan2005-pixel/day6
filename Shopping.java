import java.util.*;

public class Shopping {

    static double discount(double amount){
        return amount*0.10;
    }

    static double finalBill(double amount){
        return amount-discount(amount);
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        double amount=sc.nextDouble();

        System.out.println("Discount = "+discount(amount));
        System.out.println("Final Bill = "+finalBill(amount));
    }
}