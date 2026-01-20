import java.util.Scanner;

public class TenProblems {

    // ONE Scanner for the whole program
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Call the problems one by one
        problem1();   // Sum of two numbers
        problem2();   // Positive or Negative
        problem3();   // Even or Odd
        problem4();   // Largest of two numbers
        problem5();   // Vowel or Consonant
        problem6();   // Sum from 1 to n
        problem7();   // Factorial
        problem8();   // Multiplication table
        problem9();   // Simple calculator
        problem10();  // Reverse a number
    }

    // 1. Take two numbers and print their sum
    static void problem1() {
        System.out.println("\nProblem 1: Sum of two numbers");
        int a = 5;
        int b = 10;
        int sum = a + b;
        System.out.println("Sum = " + sum);
    }

    // 2. Check whether a number is positive or negative
    static void problem2() {
        System.out.println("\nProblem 2: Positive or Negative");
        int n = -4;

        if (n >= 0)
            System.out.println("Positive");
        else
            System.out.println("Negative");
    }

    // 3. Check whether a number is even or odd
    static void problem3() {
        System.out.println("\nProblem 3: Even or Odd");
        int n = 7;

        if (n % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }

    // 4. Find the largest of two numbers
    static void problem4() {
        System.out.println("\nProblem 4: Largest of two numbers");
        int a = 15;
        int b = 9;

        if (a > b)
            System.out.println("Largest = " + a);
        else
            System.out.println("Largest = " + b);
    }

    // 5. Check whether a character is vowel or consonant
    static void problem5() {
        System.out.println("\nProblem 5: Vowel or Consonant");
        char ch = 'e';

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            System.out.println("Vowel");
        else
            System.out.println("Consonant");
    }

    // 6. Find sum of numbers from 1 to n
    static void problem6() {
        System.out.println("\nProblem 6: Sum from 1 to n");
        int n = 5;
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum = " + sum);
    }

    // 7. Find factorial of a number
    static void problem7() {
        System.out.println("\nProblem 7: Factorial");
        int n = 5;
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial = " + fact);
    }

    // 8. Print multiplication table of a number
    static void problem8() {
        System.out.println("\nProblem 8: Multiplication Table");
        int n = 3;

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // 9. Simple calculator using switch
    static void problem9() {
        System.out.println("\nProblem 9: Simple Calculator");

        int a = 10;
        int b = 5;
        char op = '+';

        switch (op) {
            case '+':
                System.out.println("Result = " + (a + b));
                break;
            case '-':
                System.out.println("Result = " + (a - b));
                break;
            case '*':
                System.out.println("Result = " + (a * b));
                break;
            case '/':
                System.out.println("Result = " + (a / b));
                break;
            default:
                System.out.println("Invalid operator");
        }
    }

    // 10. Reverse a number
    static void problem10() {
        System.out.println("\nProblem 10: Reverse a number");
        int n = 1234;
        int rev = 0;

        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        System.out.println("Reversed number = " + rev);
    }
}
