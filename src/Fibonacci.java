public class Fibonacci {
    static int count = 0;
    public static int fib(int n) {
        count++;
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        int n = 5;
        int result = fib(n);
        System.out.println("Result: " + result);
        System.out.println("Calls: " + count);
    }
}