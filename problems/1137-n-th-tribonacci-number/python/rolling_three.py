class Solution:
    def tribonacci(self, n: int) -> int:
        a, b, c = 0, 1, 1  # T(0), T(1), T(2)
        for _ in range(n):
            a, b, c = b, c, a + b + c  # slide the window of three one step
        return a
