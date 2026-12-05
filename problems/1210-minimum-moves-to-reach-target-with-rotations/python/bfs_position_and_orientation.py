class Solution:
    def minimumMoves(self, grid: List[List[int]]) -> int:
        n = len(grid)
        # state: the tail cell (r, c) and the orientation: 0 = horizontal (head at c + 1), 1 = vertical (head at r + 1)
        start, goal = (0, 0, 0), (n - 1, n - 2, 0)
        dist = {start: 0}
        queue = deque([start])
        while queue:
            state = queue.popleft()
            if state == goal:
                return dist[state]
            r, c, o = state
            moves = []
            if o == 0:
                if c + 2 < n and grid[r][c + 2] == 0:
                    moves.append((r, c + 1, 0))  # slide right
                if r + 1 < n and grid[r + 1][c] == 0 and grid[r + 1][c + 1] == 0:
                    moves.append((r + 1, c, 0))  # move down
                    moves.append((r, c, 1))  # rotate clockwise around the tail
            else:
                if r + 2 < n and grid[r + 2][c] == 0:
                    moves.append((r + 1, c, 1))  # slide down
                if c + 1 < n and grid[r][c + 1] == 0 and grid[r + 1][c + 1] == 0:
                    moves.append((r, c + 1, 1))  # move right
                    moves.append((r, c, 0))  # rotate counter-clockwise around the tail
            for nxt in moves:
                if nxt not in dist:
                    dist[nxt] = dist[state] + 1
                    queue.append(nxt)
        return -1
