class Solution:
    def maxDistance(self, grid: List[List[int]]) -> int:
        n = len(grid)
        frontier = [(r, c) for r in range(n) for c in range(n) if grid[r][c]]  # all land: distance 0
        if not frontier or len(frontier) == n * n:
            return -1  # no land, or no water
        seen = set(frontier)
        distance = -1
        while frontier:
            distance += 1  # the cells in `frontier` are at this distance from the nearest land
            nxt = []
            for r, c in frontier:
                for cell in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= cell[0] < n and 0 <= cell[1] < n and cell not in seen:
                        seen.add(cell)
                        nxt.append(cell)
            frontier = nxt
        return distance
