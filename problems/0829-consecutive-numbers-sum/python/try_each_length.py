class Solution:
    def consecutiveNumbersSum(self, n: int) -> int:
        ways = 0
        k = 1
        # k terms starting at a: n = k * a + k (k - 1) / 2, with a >= 1
        while k * (k - 1) // 2 < n:
            if (n - k * (k - 1) // 2) % k == 0:
                ways += 1
            k += 1
        return ways
