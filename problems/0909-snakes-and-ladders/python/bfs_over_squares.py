class Solution:
    def snakesAndLadders(self, board: List[List[int]]) -> int:
        n = len(board)
        last = n * n
        jump = [0]  # jump[s]: destination of the snake or ladder on square s, or -1 (index 0 unused)
        for row, cells in enumerate(reversed(board)):  # rows from the bottom, alternating direction
            jump.extend(cells if row % 2 == 0 else reversed(cells))
        dist = {1: 0}
        queue = deque([1])
        while queue:
            cur = queue.popleft()
            if cur == last:
                return dist[cur]
            for nxt in range(cur + 1, min(cur + 6, last) + 1):
                dest = jump[nxt] if jump[nxt] != -1 else nxt  # at most one snake or ladder per move
                if dest not in dist:
                    dist[dest] = dist[cur] + 1
                    queue.append(dest)
        return -1
