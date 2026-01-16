package h2;

public class H2_main {

    private static long[] cache = new long[1001];

    public static void main(String[] args) {
        benchmark(35);
    }

    public static void benchmark(int n) {

        long start = System.nanoTime();
        long r1 = fibonacci(n);
        long end = System.nanoTime();
        System.out.println("Result (fibonacci): " + r1);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

        start = System.nanoTime();
        long r2 = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("Result (fibonacciCached): " + r2);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));

        start = System.nanoTime();
        long r3 = fibonacciIterative(n);
        end = System.nanoTime();
        System.out.println("Result (fibonacciIterative): " + r3);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
    }

    public static long fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n <= 2) {
            return 1;
        }

        if (cache[n] != 0) {
            return cache[n];
        }

        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        return cache[n];
    }

    public static long fibonacciIterative(int n) {
        if (n <= 2) {
            return 1;
        }

        long a = 1;
        long b = 1;

        for (int i = 3; i <= n; i++) {
            long c = a + b;
            a = b;
            b = c;
        }

        return b;
    }
}