/* This program accepts 5 integers as user-inputs. It then utilizes recursion to 
calculate the product of the 5 integers. */

import java.util.Scanner;
import java.util.Arrays;

public class RecursiveProduct {
    
    public static int recursiveMultiplication(int[] numbers, int index) {
        /*A method that utilizes recursion to calculate the product of 5 integers. 
        It takes an array containing the 5 integers*/
        
        // Base case: If all 5 integers been processed
        if (index >= numbers.length) {
            return 1;
        }
        
        // Recursive case: recursively multiply current number by the product of remaining numbers
        return numbers[index] * recursiveMultiplication(numbers, index + 1);
    }
    
    public static void main(String[] args) {
        System.out.println("Welcome to The Product Calculator.");
        System.out.println("Please Start by Entering 5 Integers to Calculate Their Product..");
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];      // an array to store the 5 inputs
        
        // A loop to receive inputs
        try {
            for (int i = 0; i < 5; i++) {
                System.out.print("Enter value #" + (i + 1) + " : ");
                numbers[i] = scanner.nextInt();             // receive integer as input and add to the array
            }
        
            // Calculate the product
            int product = recursiveMultiplication(numbers, 0);
        
            // Display multiplication result
            System.out.println("The 5 numbers entered are: " + Arrays.toString(numbers));  
            System.out.println("The product of the 5 numbers = " + product);
        } catch (Exception e) {
            System.out.println("An error occured. All 5 inputs must be integers");
        }
        
        scanner.close();
    }
}