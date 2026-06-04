import java.util.*;

public class Employee {

    static double hra(double basic){
        return basic*0.20;
    }

    static double da(double basic){
        return basic*0.10;
    }

    static double grossSalary(double basic){
        return basic+hra(basic)+da(basic);
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        double basic=sc.nextDouble();

        System.out.println("Gross Salary = "+grossSalary(basic));
    }
}
