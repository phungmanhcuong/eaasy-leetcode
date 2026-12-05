class Solution:
    def minimumPossibleSum(self, n: int, target: int) -> int:
        low = min(n, target // 2)  # 1..target/2
        high = n - low  # target, target+1, ...
        return (low * (low + 1) // 2 + high * target + high * (high - 1) // 2) % 1_000_000_007
