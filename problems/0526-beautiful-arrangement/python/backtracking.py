class Solution:
    def countArrangement(self, n: int) -> int:
        used = [False] * (n + 1)

        def fill(pos: int) -> int:
            """Number of ways to fill positions pos, pos - 1, ..., 1 with the numbers not used yet."""
            if pos == 0:
                return 1
            ways = 0
            for x in range(1, n + 1):
                if not used[x] and (x % pos == 0 or pos % x == 0):
                    used[x] = True
                    ways += fill(pos - 1)
                    used[x] = False
            return ways

        return fill(n)  # the large positions have the fewest candidates: fill them first
