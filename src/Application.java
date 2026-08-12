import java.util.Random;

public class Application {
    static int[] numbers = new int[20];

    public static void fillArray() {
        Random random = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }
    }

    public static int getSum(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return sum;
    }

    public static double getAverage(int[] arr) {
        return (double) getSum(arr) / arr.length;
    }

    public static double getMaxValue(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    public static double getSecondMaxValue(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        return secondMax;
    }

    public static double getMinValue(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    public static double getSecondMinValue(int[] arr) {
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } else if (arr[i] < secondMin && arr[i] != min) {
                secondMin = arr[i];
            }
        }

        return secondMin;
    }

    public static void sortArray(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void printArray(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i]);

            if (i < arr.length - 1) {
                System.out.print(" - ");
            }
        }

        System.out.println();
    }


    static void main(String[] args) {

        System.out.println("Welcome to NumberAnalyzer!");

        fillArray();

        System.out.print("Initial Array:");
        printArray(numbers);

        System.out.println("------------------------------------");

        System.out.println("Sum: " + getSum(numbers));
        System.out.println("Average: " + getAverage(numbers));
        System.out.println("Max: " + getMaxValue(numbers));
        System.out.println("Second Max: " + getSecondMaxValue(numbers));
        System.out.println("Min: " + getMinValue(numbers));
        System.out.println("Second Min: " + getSecondMinValue(numbers));

        System.out.println("------------------------------------");

        sortArray(numbers);

        System.out.print("Sorted Array:");
        printArray(numbers);
    }




}
