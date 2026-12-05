class Solution:
    def highestRankedKItems(self, grid: List[List[int]], pricing: List[int], start: List[int], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        low, high = pricing
        dist = {tuple(start): 0}
        queue = deque([tuple(start)])
        items = []  # (distance, price, row, col)
        while queue:
            r, c = queue.popleft()
            if low <= grid[r][c] <= high:
                items.append((dist[(r, c)], grid[r][c], r, c))
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and grid[nr][nc] != 0 and (nr, nc) not in dist:  # 0 is a wall
                    dist[(nr, nc)] = dist[(r, c)] + 1
                    queue.append((nr, nc))
        items.sort()  # closer, cheaper, higher row, left column first
        return [[r, c] for _, _, r, c in items[:k]]
