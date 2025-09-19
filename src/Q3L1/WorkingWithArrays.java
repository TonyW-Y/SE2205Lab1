package Q3L1;
import java.util.Scanner;

public class WorkingWithArrays {
    public static Scanner sc = new Scanner(System.in);

    public static double[] mma5MethodYue(double[] arr){
        double minValue = arr[0];
        double maxValue = arr[0];
        double sum = 0;
        double count = 0;

        //loop through arr
        for(int i=0;i<arr.length;i++) {
            if(arr[i] % 5 == 0){
                //Find min

                if (arr[i] < minValue) {
                    minValue = arr[i];
                }
                //Find max
                if (arr[i] > maxValue) {
                    maxValue = arr[i];
                }
                sum += arr[i];
                count++;

            }
        }

        //Return a double-type reference of a 1D array
        if(count == 0){
            System.out.printf("\nIn the array, there was no number ‘divisible by 5’ and hence the average remains 0.00.%n");
            return new double[]{0, 0, 0, 251413222, count};
        } else {
            System.out.printf("Found %.0f numbers that are divisible by 5%n", count);
            return new double[]{maxValue, minValue, sum/count, 251413222, count};
        }
    }

    // header method
    public static void myHeader(int i){
        System.out.println("=======================================================");
        System.out.println("Lab Exercise 1-Q"+i);
        System.out.println("Prepared By: Yue Wang");
        System.out.println("Student Number: 251413222");
        System.out.println("Goal of this Exercise: Working with arrays and conditional statements!");
        System.out.println("=======================================================");

    }

    // footer method
    public static void myFooter(int i){
        System.out.println("=======================================================");
        System.out.println("Completion of Lab Exercise 1-Q"+i+" is successful!");
        System.out.println("Signing off - Yue");
        System.out.println("=======================================================");

    }

    public static void main(String[] args) {
        myHeader(3);
        //prompt for array size
        System.out.print("Enter array size: ");
        int arrSize = sc.nextInt();
        double[] arr = new double[arrSize];
        //prompt for value
        for(int i = 1; i < arrSize + 1; i++){
            System.out.print("Enter value "+i+": ");
            double num = sc.nextDouble();
            arr[i-1] = num;
        }

        //print max min average and student number
        System.out.println("\nHere is the result......");
        double[] ans = mma5MethodYue(arr);
        if(ans[4] != 0){
            System.out.printf("The max is %.2f.%n", ans[0]);
            System.out.printf("The min is %.2f.%n", ans[1]);
            System.out.printf("The average of the ‘divisible by 5 numbers’ is %.2f.%n", ans[2]);
            System.out.printf("My student number is %.0f.%n", ans[3]);
        }

        myFooter(3);
    }


}
