// File: ArrayIntroLab.java
import java.util.Scanner;

public class ArrayIntroLab {

    public static void main(String[] args) {
        // 1. Declare and initialize an array of 5 integers
        int[] numbers = {12, 45, 7, 23, 34};

        // 2. Print all elements using a for loop
        System.out.println("Using for loop:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        // 3. Print all elements using a while loop
        System.out.println("\nUsing while loop:");
        int i = 0;
        while (i < numbers.length) {
            System.out.println("Index " + i + ": " + numbers[i]);
            i++;
        }

        // 4. Print all elements using a do-while loop
        System.out.println("\nUsing do-while loop:");
        i = 0;
        do {
            System.out.println("Index " + i + ": " + numbers[i]);
            i++;
        } while (i < numbers.length);

        // 5. Print the sum of all elements
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("\nSum of all elements: " + sum);

        // 6. Print the largest element in the array
        int largest = numbers[0];
        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }
        System.out.println("Largest element: " + largest);

        // 7. Print the array in reverse order
        System.out.println("\nArray in reverse order:");
        for (int j = numbers.length - 1; j >= 0; j--) {
            System.out.println("Index " + j + ": " + numbers[j]);
        }
    }
}
