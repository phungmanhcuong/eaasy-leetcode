class Solution:
    def trapRainWater(self, heightMap: List[List[int]]) -> int:
        m, n = len(heightMap), len(heightMap[0])
        # water surface at each cell: the border is fixed, inner cells start "full to the top"
        level = [
            [heightMap[r][c] if r in (0, m - 1) or c in (0, n - 1) else inf for c in range(n)]
            for r in range(m)
        ]
        changed = True
        while changed:  # lower the levels until nothing can drain any more
            changed = False
            for r in range(1, m - 1):
                for c in range(1, n - 1):
                    lowest = min(level[r + 1][c], level[r - 1][c], level[r][c + 1], level[r][c - 1])
                    want = max(heightMap[r][c], lowest)  # water drains to the lowest neighbouring surface
                    if want < level[r][c]:
                        level[r][c] = want
                        changed = True
        return sum(level[r][c] - heightMap[r][c] for r in range(m) for c in range(n))
