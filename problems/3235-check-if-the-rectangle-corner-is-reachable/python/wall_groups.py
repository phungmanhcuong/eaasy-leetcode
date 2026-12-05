class Solution:
    def canReachCorner(self, xCorner: int, yCorner: int, circles: List[List[int]]) -> bool:
        n = len(circles)
        X, Y = xCorner, yCorner
        parent = list(range(n + 2))  # n = "top or left side", n + 1 = "bottom or right side"

        def find(a: int) -> int:
            while parent[a] != a:
                parent[a] = parent[parent[a]]
                a = parent[a]
            return a

        def covers(x: int, y: int, r: int, px: int, py: int) -> bool:
            return (x - px) ** 2 + (y - py) ** 2 <= r * r

        for i, (x, y, r) in enumerate(circles):
            if covers(x, y, r, 0, 0) or covers(x, y, r, X, Y):
                return False  # a corner itself is blocked
            if (x <= r and y <= Y) or (abs(y - Y) <= r and x <= X):
                parent[find(i)] = find(n)  # touches the top or left side
            if (abs(x - X) <= r and y <= Y) or (y <= r and x <= X):
                parent[find(i)] = find(n + 1)  # touches the bottom or right side
            for j in range(i):
                x2, y2, r2 = circles[j]
                touch = (x - x2) ** 2 + (y - y2) ** 2 <= (r + r2) ** 2
                # the touching point (between the centres, split by the radii) must lie inside the rectangle
                inside = x * r2 + x2 * r < (r + r2) * X and y * r2 + y2 * r < (r + r2) * Y
                if touch and inside:
                    parent[find(i)] = find(j)
        return find(n) != find(n + 1)  # no wall from one side to the other
