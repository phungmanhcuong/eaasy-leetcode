class Solution:
    def calculateMinimumHP(self, dungeon: List[List[int]]) -> int:
        n = len(dungeon[0])

        def survives(start: int) -> bool:
            """Can the knight reach the princess when starting with `start` points?"""
            # best[c]: largest health possible on leaving cell (r, c); 0 means "cannot be reached alive"
            best = [0] * (n + 1)
            for r, row in enumerate(dungeon):
                for c in range(n):
                    if r == 0 and c == 0:
                        came = start
                    else:
                        came = max(best[c + 1], best[c] if c > 0 else 0)
                    best[c + 1] = max(0, came + row[c]) if came > 0 else 0
            return best[n] > 0

        lo = 1
        hi = 1 + sum(-x for row in dungeon for x in row if x < 0)  # surviving every demon is certainly enough
        while lo < hi:  # smallest starting health that works
            mid = (lo + hi) // 2
            if survives(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo
