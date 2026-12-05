class Solution:
    def climbStairs(self, n: int) -> int:
        prev, cur = 1, 1  # ways to stand on step i - 1 and on step i, starting at the ground and step 1
        for _ in range(2, n + 1):
            prev, cur = cur, prev + cur  # last move was a double step or a single step
        return cur
