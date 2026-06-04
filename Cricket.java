import java.util.*;

public class Cricket {

    static int totalRuns(int[] runs){
        int sum=0;

        for(int r:runs)
            sum+=r;

        return sum;
    }

    static double strikeRate(int runs,int balls){
        return (runs*100.0)/balls;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int runs=sc.nextInt();
        int balls=sc.nextInt();

        System.out.println("Strike Rate = "+strikeRate(runs,balls));
    }
}
