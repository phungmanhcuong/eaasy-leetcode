class Solution:
    def minimumSum(self, n: int, k: int) -> int:
        low = min(n, k // 2)  # 1..k/2: the smaller number of each forbidden pair
        high = n - low  # the rest: k, k+1, ...
        return low * (low + 1) // 2 + high * k + high * (high - 1) // 2
