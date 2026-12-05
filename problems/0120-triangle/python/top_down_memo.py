class Solution:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        @cache
        def cheapest(r: int, c: int) -> int:
            """Cheapest path from (r, c) down to the last row."""
            if r == len(triangle):
                return 0
            return triangle[r][c] + min(cheapest(r + 1, c), cheapest(r + 1, c + 1))

        return cheapest(0, 0)
