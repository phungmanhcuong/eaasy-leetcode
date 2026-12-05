class Solution:
    def highestPeak(self, isWater: List[List[int]]) -> List[List[int]]:
        m, n = len(isWater), len(isWater[0])
        height = [[-1] * n for _ in range(m)]
        queue = deque()
        for r in range(m):
            for c in range(n):
                if isWater[r][c]:
                    height[r][c] = 0  # all water cells start the search together
                    queue.append((r, c))
        while queue:
            r, c = queue.popleft()
            for y, x in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= y < m and 0 <= x < n and height[y][x] == -1:
                    height[y][x] = height[r][c] + 1  # one step further from water
                    queue.append((y, x))
        return height
