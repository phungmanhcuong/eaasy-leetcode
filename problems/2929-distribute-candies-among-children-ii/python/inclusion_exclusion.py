class Solution:
    def distributeCandies(self, n: int, limit: int) -> int:
        def ways(m: int) -> int:
            """Ways to split m candies among 3 children with no limit: C(m + 2, 2)."""
            return (m + 2) * (m + 1) // 2 if m >= 0 else 0

        over = limit + 1  # giving a child more than limit = giving it limit + 1 first
        return ways(n) - 3 * ways(n - over) + 3 * ways(n - 2 * over) - ways(n - 3 * over)
