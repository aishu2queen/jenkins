package org.example;
import java.util.Scanner;
public class SimpleFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the number of terms in Fibonacci series: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a positive integer.");
            return;
        }

        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Number of terms must be greater than 0.");
            return;
        }


        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + (i < n ? ", " : ""));


            int next = first + second;
            first = second;
            second = next;
        }

        scanner.close();
    }
}

