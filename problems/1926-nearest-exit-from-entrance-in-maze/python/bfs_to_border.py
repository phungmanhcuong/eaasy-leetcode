class Solution:
    def nearestExit(self, maze: List[List[str]], entrance: List[int]) -> int:
        m, n = len(maze), len(maze[0])
        start = tuple(entrance)
        seen = {start}
        queue = deque([(start, 0)])
        while queue:
            (r, c), steps = queue.popleft()
            for y, x in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= y < m and 0 <= x < n and maze[y][x] == "." and (y, x) not in seen:
                    if y in (0, m - 1) or x in (0, n - 1):
                        return steps + 1  # a border cell: an exit (never the entrance, which is already seen)
                    seen.add((y, x))
                    queue.append(((y, x), steps + 1))
        return -1
