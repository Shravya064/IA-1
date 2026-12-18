
import java.util.Scanner;

public class AverageCalculator {

    public static double averageOfThree(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static double averageOfTwo(double a, double b) {
        return (a + b) / 2;
    }

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 numbers:");
        double avg3 = averageOfThree(2, 3, 4);
        System.out.println("Average of 3 numbers = " + avg3);

        System.out.println("Enter 2 numbers:");
        double avg2 = averageOfTwo(2, 3);
        System.out.println("Average of 2 numbers = " + avg2);

        sc.close();
    }
}
