import java.util.*;

public class Movie {

    static double totalCost(int adults,int children){
        return adults*150 + children*100;
    }

    static double discount(double total){
        if(total>1000)
            return total*0.10;
        return 0;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int adults=sc.nextInt();
        int children=sc.nextInt();

        double total=totalCost(adults,children);

        System.out.println("Total = "+total);
        System.out.println("Discount = "+discount(total));
        System.out.println("Payable = "+(total-discount(total)));
    }
}