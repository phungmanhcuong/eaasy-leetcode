class Solution:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)

        def reachable(t: int) -> bool:
            """Can the far corner be reached using only cells of height <= t?"""
            seen = {(0, 0)}
            stack = [(0, 0)]
            while stack:
                r, c = stack.pop()
                if r == c == n - 1:
                    return True
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < n and 0 <= nc < n and (nr, nc) not in seen and grid[nr][nc] <= t:
                        seen.add((nr, nc))
                        stack.append((nr, nc))
            return False

        lo, hi = max(grid[0][0], grid[-1][-1]), n * n - 1  # both corners must be under water
        while lo < hi:
            mid = (lo + hi) // 2
            if reachable(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo
