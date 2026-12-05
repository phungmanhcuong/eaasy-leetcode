class Solution {
    public int findMinFibonacciNumbers(int k) {
        List<Integer> fib = new ArrayList<>();
        fib.add(1);
        fib.add(1);
        while (fib.get(fib.size() - 1) <= k - fib.get(fib.size() - 2)) {
            fib.add(fib.get(fib.size() - 1) + fib.get(fib.size() - 2)); // all Fibonacci numbers up to k
        }
        int count = 0;
        for (int i = fib.size() - 1; i >= 0 && k > 0; i--) {
            if (fib.get(i) <= k) {
                k -= fib.get(i); // take the largest one that still fits
                count++;
            }
        }
        return count;
    }
}
