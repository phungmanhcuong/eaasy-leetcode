class Solution:
    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:
        m, n = len(land), len(land[0])
        res = []
        for r in range(m):
            for c in range(n):
                if land[r][c] and (r == 0 or not land[r - 1][c]) and (c == 0 or not land[r][c - 1]):  # a corner
                    r2, c2 = r, c
                    while r2 + 1 < m and land[r2 + 1][c]:
                        r2 += 1  # down to the bottom edge
                    while c2 + 1 < n and land[r][c2 + 1]:
                        c2 += 1  # right to the right edge
                    res.append([r, c, r2, c2])
        return res
