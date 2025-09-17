package Q3L1;
import java.util.Scanner;

public class WorkingWithArrays {
    public static Scanner sc = new Scanner(System.in);

    public static double[] mma5MethodYue(double[] arr){
        double min = arr[0];
        double max = arr[0];
        double sum = 0;
        double count = 0;
        double average;

        for(int i=0;i<arr.length;i++) {
            if(arr[i] % 5 == 0){
                //Find min

                if (arr[i] < min) {
                    min = arr[i];
                }
                //Find max
                if (arr[i] > max) {
                    max = arr[i];
                }
                sum += arr[i];
                count++;

            }
        }
        if (count > 0) {
            average = sum/count;
        }
        else{
            average = 0;
        }


        double[] finalArr = {count,max,min,average,251413222};
        return finalArr;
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
        System.out.print("Enter array size: ");
        int arrSize = sc.nextInt();
        double[] arr = new double[arrSize];

        for(int i = 1; i < arrSize + 1; i++){
            System.out.print("Enter value "+i+": ");
            double num = sc.nextDouble();
            arr[i-1] = num;
        }

        double[] ans = mma5MethodYue(arr);
        if(ans[0] == 0){
            System.out.println("\nHere is the result......");
            System.out.printf("\nIn the array, there was no number ‘divisible by 5’ and hence the average remains %.2f.%n", ans[3]);
        }

        else{
            System.out.println("\nHere is the result......");
            System.out.printf("Found %.0f numbers that are divisible by 5\n",ans[0]);
            System.out.printf("The max is %.2f.%n",ans[1]);
            System.out.printf("The min is %.2f.%n",ans[2]);
            System.out.printf("The average of the ‘divisible by 5 numbers’ is %.2f.%n",ans[3]);
            System.out.printf("My student number is %.0f.%n",ans[4]);
        }

        myFooter(3);
    }





}
