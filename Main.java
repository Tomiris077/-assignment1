import java.util.Scanner;

public class Main {

    // ===== Task 1 =====
    static void printDigits(int n) {
        if (n == 0) return;
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    // ===== Task 2 =====
    static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    // ===== Task 3 =====
    static boolean isPrime(int n, int i) {
        if (n <= 2) return n == 2;
        if (n % i == 0) return false;
        if (i * i > n) return true;
        return isPrime(n, i + 1);
    }

    // ===== Task 4 =====
    static int factorial(int n) {
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    // ===== Task 5 =====
    static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // ===== Task 6 =====
    static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    // ===== Task 7 =====
    static void reversePrint(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reversePrint(n - 1, sc);
        System.out.print(x + " ");
    }

    // ===== Task 8 =====
    static boolean onlyDigits(String s, int i) {
        if (i == s.length()) return true;
        if (!Character.isDigit(s.charAt(i))) return false;
        return onlyDigits(s, i + 1);
    }

    // ===== Task 9 =====
    static int countChars(String s) {
        if (s.equals("")) return 0;
        return 1 + countChars(s.substring(1));
    }

    // ===== Task 10 =====
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== Task 1 =====
        System.out.println("Task 1: Print digits");
        int n1 = sc.nextInt();
        printDigits(n1);

        // ===== Task 2 =====
        System.out.println("\nTask 2: Average");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        double avg = (double) sum(arr, size) / size;
        System.out.println(avg);

        // ===== Task 3 =====
        System.out.println("\nTask 3: Prime or Composite");
        int n3 = sc.nextInt();
        System.out.println(isPrime(n3, 2) ? "Prime" : "Composite");

        // ===== Task 4 =====
        System.out.println("\nTask 4: Factorial");
        int n4 = sc.nextInt();
        System.out.println(factorial(n4));

        // ===== Task 5 =====
        System.out.println("\nTask 5: Fibonacci");
        int n5 = sc.nextInt();
        System.out.println(fibonacci(n5));

        // ===== Task 6 =====
        System.out.println("\nTask 6: Power");
        int a = sc.nextInt();
        int n6 = sc.nextInt();
        System.out.println(power(a, n6));

        // ===== Task 7 =====
        System.out.println("\nTask 7: Reverse");
        int count = sc.nextInt();
        reversePrint(count, sc);
        System.out.println();

        // ===== Task 8 =====
        System.out.println("\nTask 8: Only digits");
        String s = sc.next();
        System.out.println(onlyDigits(s, 0) ? "Yes" : "No");

        // ===== Task 9 =====
        System.out.println("\nTask 9: Count characters");
        String s2 = sc.next();
        System.out.println(countChars(s2));

        // ===== Task 10 =====
        System.out.println("\nTask 10: GCD");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println(gcd(x, y));
    }
}