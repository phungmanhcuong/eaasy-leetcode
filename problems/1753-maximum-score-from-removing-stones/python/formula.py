class Solution:
    def maximumScore(self, a: int, b: int, c: int) -> int:
        total = a + b + c
        # every turn uses 2 stones; and every turn uses at least one stone outside the largest pile
        return min(total // 2, total - max(a, b, c))
