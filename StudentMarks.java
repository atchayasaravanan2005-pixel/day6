import java.util.*;

public class StudentMarks {

    static int total(int[] marks){
        int sum=0;
        for(int m:marks)
            sum+=m;
        return sum;
    }

    static double average(int total){
        return total/5.0;
    }

    static void passFail(int[] marks){
        for(int m:marks){
            if(m<35){
                System.out.println("Fail");
                return;
            }
        }
        System.out.println("Pass");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[] marks=new int[5];

        for(int i=0;i<5;i++)
            marks[i]=sc.nextInt();

        int totalMarks=total(marks);

        System.out.println("Total = "+totalMarks);
        System.out.println("Average = "+average(totalMarks));
        passFail(marks);
    }
}
