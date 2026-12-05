class Solution:
    def findMinFibonacciNumbers(self, k: int) -> int:
        fib = [1, 1]
        while fib[-1] + fib[-2] <= k:
            fib.append(fib[-1] + fib[-2])  # all Fibonacci numbers up to k
        count = 0
        for f in reversed(fib):
            if f <= k:
                k -= f  # take the largest one that still fits
                count += 1
        return count
