package Recursion;

public class ClimbingStairs {
    static void main() {

        System.out.println(climb(5));

    }
    static int climb(int n) {
            if (n <= 2) return n; // base cases
            return climb(n - 1) + climb(n - 2); // Fibonacci recurrence
        }
    }
