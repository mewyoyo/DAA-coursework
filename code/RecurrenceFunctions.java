public class RecurrenceFunctions {
    static int calls = 0;
    static int work = 0;

    static void reset() {
        calls = 0;
        work = 0;
    }

    // --- Task 1: Decreasing Functions ---

    // Function 1: T(n) = T(n - 1) + 1  -> O(n)
    static void task1Func1(int n) {
        calls++;
        if (n > 0) {
            work++;
            task1Func1(n - 1);
        }
    }

    // Function 2: T(n) = T(n - 1) + n  -> O(n^2)
    static void task1Func2(int n) {
        calls++;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                work++;
            }
            task1Func2(n - 1);
        }
    }

    // Function 3: T(n) = T(n - 1) + log n  -> O(n log n)
    static void task1Func3(int n) {
        calls++;
        if (n > 0) {
            for (int i = 1; i < n; i = i * 2) {
                work++;
            }
            task1Func3(n - 1);
        }
    }

    // Function 4: T(n) = 2T(n - 1) + 1  -> O(2^n)
    static void task1Func4(int n) {
        calls++;
        if (n > 0) {
            work++;
            task1Func4(n - 1);
            task1Func4(n - 1);
        }
    }

    // --- Task 2: Dividing Functions ---

    // Function 1: T(n) = T(n / 2) + 1  -> Theta(log n)
    static void task2Func1(int n) {
        calls++;
        if (n > 1) {
            work++;
            task2Func1(n / 2);
        }
    }

    // Function 2: T(n) = T(n / 2) + n  -> Theta(n)
    static void task2Func2(int n) {
        calls++;
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                work++;
            }
            task2Func2(n / 2);
        }
    }

    // Function 3: T(n) = 2T(n / 2) + n  -> Theta(n log n)
    static void task2Func3(int n) {
        calls++;
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                work++;
            }
            task2Func3(n / 2);
            task2Func3(n / 2);
        }
    }

    public static void main(String[] args) {
        int n = 16; // Для Task 1 Func 4 лучше не ставить слишком большое n (растёт как 2^n)
        System.out.println("=== Testing with n = " + n + " ===");

        reset(); task1Func1(n);
        System.out.println("T1F1 O(n):        calls=" + calls + ", work=" + work);

        reset(); task1Func2(n);
        System.out.println("T1F2 O(n^2):      calls=" + calls + ", work=" + work);

        reset(); task1Func3(n);
        System.out.println("T1F3 O(n log n):  calls=" + calls + ", work=" + work);

        reset(); task1Func4(8); // n = 8, чтобы не было огромного числа вызовов
        System.out.println("T1F4 O(2^n) [n=8]: calls=" + calls + ", work=" + work);

        reset(); task2Func1(n);
        System.out.println("T2F1 O(log n):    calls=" + calls + ", work=" + work);

        reset(); task2Func2(n);
        System.out.println("T2F2 O(n):        calls=" + calls + ", work=" + work);

        reset(); task2Func3(n);
        System.out.println("T2F3 O(n log n):  calls=" + calls + ", work=" + work);
    }
}
