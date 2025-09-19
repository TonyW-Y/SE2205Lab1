package Q2L1;

public class GenericClassDemo {
    // generic print method
    public static <T> void print(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        //prints new line
        System.out.println();
    }

    public static void main(String[] args) {
        //header
        myHeader(2);

        // two int assign any values
        int a = 10, b = 20;
        //Declare a Double type Pair variable
        Pair<Double> doublePair = new Pair<>();
        System.out.println("Current Order: " + doublePair);
        doublePair.setPair(3.5, 5.0);
        System.out.println("Regular Order: " + doublePair);
        doublePair.reversePair();
        System.out.println("Reversed Order: " + doublePair);

        // String array
        String[] names = {"Yue", "Wang"};

        //  today's date
        Integer[] today = {17, 9, 2025};

        // use generic print method
        print(names);
        print(today);

        //footer
        myFooter(2);
    }


    public static void myHeader(int i){
        System.out.println("=======================================================");
        System.out.println("Lab Exercise 1-Q"+i);
        System.out.println("Prepared By: Yue Wang");
        System.out.println("Student Number: 251413222");
        System.out.println("Goal of this Exercise: Working with Generic Classes");
        System.out.println("=======================================================");

    }

    // footer method
    public static void myFooter(int i){
        System.out.println("=======================================================");
        System.out.println("Completion of Lab Exercise 1-Q"+i+" is successful!");
        System.out.println("Signing off - Yue");
        System.out.println("=======================================================");

    }
}
