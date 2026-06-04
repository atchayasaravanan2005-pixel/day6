import java.util.*;

public class FoodDelivery {

    static double deliveryCharge(double amount){
        if(amount >= 500)
            return 0;
        return 50;
    }

    static double finalAmount(double amount){
        return amount + deliveryCharge(amount);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double orderAmount = sc.nextDouble();

        System.out.println("Delivery Charge = " + deliveryCharge(orderAmount));
        System.out.println("Final Amount = " + finalAmount(orderAmount));
    }
}
