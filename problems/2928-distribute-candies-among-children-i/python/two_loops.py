class Solution:
    def distributeCandies(self, n: int, limit: int) -> int:
        return sum(1 for a in range(min(n, limit) + 1) for b in range(min(n - a, limit) + 1)
                   if n - a - b <= limit)  # the third child gets the rest
