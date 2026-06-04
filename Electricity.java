import java.util.*;

public class Electricity {

    static double calculateBill(int units){

        if(units<=100)
            return units*1.5;

        else if(units<=200)
            return units*2.5;

        else
            return units*4;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int units=sc.nextInt();

        System.out.println("Bill = "+calculateBill(units));
    }
}
