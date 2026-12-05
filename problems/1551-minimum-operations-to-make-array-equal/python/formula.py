class Solution:
    def minOperations(self, n: int) -> int:
        # the lower half 1, 3, 5, ... each moves up to n: (n - 1) + (n - 3) + ... = n * n // 4
        return n * n // 4
