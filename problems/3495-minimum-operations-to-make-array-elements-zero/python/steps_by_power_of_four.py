class Solution:
    def minOperations(self, queries: List[List[int]]) -> int:
        def steps_up_to(x: int) -> int:
            """Total steps for all numbers 1 .. x: numbers in [4^(d-1), 4^d - 1] need d steps."""
            total, low, d = 0, 1, 1
            while low <= x:
                total += (min(x, 4 * low - 1) - low + 1) * d
                low, d = low * 4, d + 1
            return total

        return sum((steps_up_to(r) - steps_up_to(l - 1) + 1) // 2 for l, r in queries)  # two steps per operation
