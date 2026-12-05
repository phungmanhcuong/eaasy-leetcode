class Solution:
    def shortestBridge(self, grid: List[List[int]]) -> int:
        n = len(grid)
        dirs = ((1, 0), (-1, 0), (0, 1), (0, -1))
        # 1. find one land cell and flood-fill its island
        start = next((r, c) for r in range(n) for c in range(n) if grid[r][c])
        seen = {start}
        stack = [start]
        while stack:
            r, c = stack.pop()
            for dr, dc in dirs:
                cell = (r + dr, c + dc)
                if 0 <= cell[0] < n and 0 <= cell[1] < n and cell not in seen and grid[cell[0]][cell[1]]:
                    seen.add(cell)
                    stack.append(cell)
        # 2. grow the island one ring of water at a time
        frontier = list(seen)  # every cell of the first island: the BFS sources
        flips = 0
        while frontier:
            nxt = []
            for r, c in frontier:
                for dr, dc in dirs:
                    cell = (r + dr, c + dc)
                    if not (0 <= cell[0] < n and 0 <= cell[1] < n) or cell in seen:
                        continue
                    if grid[cell[0]][cell[1]]:
                        return flips  # unseen land belongs to the other island
                    seen.add(cell)
                    nxt.append(cell)
            frontier = nxt
            flips += 1
        return -1  # not reached: there are exactly two islands
