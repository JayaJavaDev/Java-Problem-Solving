// 1. Even or Odd

class TaskSolutions {

    String check(int n) {

        if (n % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }


    // 2. Result Evaluator

    String evaluateResult(int marks) {

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
            return null;
        }

        if (marks >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }


    // 3. Maximum Finder

    int findMax(int a, int b, int c) {

        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }


    // 4. Sum from 1 to N

    int sumToN(int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        return sum;
    }


    // 5. Multiplication Table

    void printTable(int n) {

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }


    // 6. Digit Counter

    int countDigits(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }

        if (n == 0) {
            return 1;
        }

        int count = 0;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        return count;
    }


    // 7. Number Reverser

    int reverseNumber(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }

        int reverse = 0;

        while (n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        return reverse;
    }


    // 8. Factorial

    long factorial(int n) {

        if (n < 0 || n > 20) {
            throw new IllegalArgumentException(
                "Input must be between 0 and 20"
            );
        }

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }


    // 9. Prime Validator

    boolean isPrime(int n) {

        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / i; i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // 10. Star Pattern

    void printPattern(int n) {

        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
public class Main {

    public static void main(String[] args) {

        TaskSolutions task = new TaskSolutions();


        // 1. Even or Odd

        System.out.println("Task 1: Even or Odd");

        System.out.println(task.check(4));
        System.out.println(task.check(7));
        System.out.println(task.check(0));


        // 2. Result Evaluator

        System.out.println("\nTask 2: Result Evaluator");

        System.out.println(task.evaluateResult(75));
        System.out.println(task.evaluateResult(40));

        task.evaluateResult(120);


        // 3. Maximum Finder

        System.out.println("\nTask 3: Maximum Finder");

        System.out.println(task.findMax(10, 25, 15));
        System.out.println(task.findMax(5, 3, 8));
        System.out.println(task.findMax(9, 9, 2));


        // 4. Sum from 1 to N

        System.out.println("\nTask 4: Sum from 1 to N");

        System.out.println(task.sumToN(5));
        System.out.println(task.sumToN(10));


        // 5. Multiplication Table

        System.out.println("\nTask 5: Multiplication Table");

        task.printTable(3);


        // 6. Digit Counter

        System.out.println("\nTask 6: Digit Counter");

        System.out.println(task.countDigits(1234));
        System.out.println(task.countDigits(9));
        System.out.println(task.countDigits(10000));
        System.out.println(task.countDigits(0));


        // 7. Number Reverser

        System.out.println("\nTask 7: Number Reverser");

        System.out.println(task.reverseNumber(1234));
        System.out.println(task.reverseNumber(500));
        System.out.println(task.reverseNumber(91));


        // 8. Factorial

        System.out.println("\nTask 8: Factorial");

        System.out.println(task.factorial(5));
        System.out.println(task.factorial(3));
        System.out.println(task.factorial(1));
        System.out.println(task.factorial(0));


        // 9. Prime Validator

        System.out.println("\nTask 9: Prime Validator");

        System.out.println(task.isPrime(7));
        System.out.println(task.isPrime(10));
        System.out.println(task.isPrime(2));
        System.out.println(task.isPrime(1));


        // 10. Star Pattern

        System.out.println("\nTask 10: Star Pattern");

        task.printPattern(4);

    }
}
