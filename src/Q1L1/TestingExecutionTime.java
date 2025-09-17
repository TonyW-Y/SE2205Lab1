package Q1L1;

import java.util.Scanner;

public class TestingExecutionTime {
    public static Scanner sc = new Scanner(System.in);

    // Driver (Main) method
    public static void main(String[] args) {
        myHeader(1); // header
        // user enter number
        System.out.print("Enter an integer number: ");
        int number = sc.nextInt();

        // if number less than zero return message & exit out
        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
            myFooter(1);
            return;
        }

        // Iterative solution in driver
        long StartTime = System.nanoTime();
        double ans = 1;
        for (int j=2;j<=number;j++) {
            ans *= j;
        }
        long EndTime = System.nanoTime();
        double duration = (EndTime - StartTime) / 1e9; // calculate duration
        System.out.printf("Factorial (%d) is %.0e%n", number, ans);
        System.out.printf("Time taken by iterative solution inside main: %.2e sec%n", duration);

        // iterative method test
        StartTime = System.nanoTime();
        ans = iterativeMethodFactorial(number);
        EndTime = System.nanoTime();
        duration = (EndTime - StartTime) / 1e9;
        System.out.printf("Factorial (%d) with iterative method is %.0e%n", number, ans);
        System.out.printf("Time taken by iterative method call: %.2e sec%n", duration);

        // recursive method test
        StartTime = System.nanoTime();
        ans = recursiveMethodFactorial(number);
        EndTime = System.nanoTime();
        duration = (EndTime - StartTime) / 1e9;
        System.out.printf("Factorial (%d) with recursive call is %.0e%n", number, ans);
        System.out.printf("Time taken by recursive method call: %.2e sec%n", duration);

        myFooter(1);// footer
    }

    // header method
    public static void myHeader(int i){
        System.out.println("=======================================================");
        System.out.println("Lab Exercise "+i+"-Q"+i);
        System.out.println("Prepared By: Yue Wang");
        System.out.println("Student Number: 251413222");
        System.out.println("Goal of this Exercise: Checking the code-execution time!");
        System.out.println("=======================================================");

    }

    // footer method
    public static void myFooter(int i){
        System.out.println("=======================================================");
        System.out.println("Completion of Lab Exercise "+i+"-Q"+i+" is successful!");
        System.out.println("Signing off - Quazi");
        System.out.println("=======================================================");

    }

    // iterative method
    public static double iterativeMethodFactorial(int n){
        double ans = 1;
        for (int j=2;j<=n;j++) {
            ans *= j;
        }
        return ans;
    }

    // recursive method
    public static double recursiveMethodFactorial(int n){
        if(n == 0 || n == 1) return 1;
        return n * recursiveMethodFactorial(n - 1);
    }


}
