class Solution:
    def resultGrid(self, image: List[List[int]], threshold: int) -> List[List[int]]:
        m, n = len(image), len(image[0])
        total = [[0] * n for _ in range(m)]  # sum of region values each cell belongs to
        count = [[0] * n for _ in range(m)]  # how many regions each cell belongs to
        for r in range(m - 2):
            for c in range(n - 2):  # the 3x3 square with top-left (r, c)
                cells = [(i, j) for i in range(r, r + 3) for j in range(c, c + 3)]
                ok = all(abs(image[i][j] - image[i][j + 1]) <= threshold for i, j in cells if j + 1 < c + 3) and \
                    all(abs(image[i][j] - image[i + 1][j]) <= threshold for i, j in cells if i + 1 < r + 3)
                if not ok:
                    continue
                value = sum(image[i][j] for i, j in cells) // 9  # the region's value, rounded down
                for i, j in cells:
                    total[i][j] += value
                    count[i][j] += 1
        return [[total[i][j] // count[i][j] if count[i][j] else image[i][j] for j in range(n)] for i in range(m)]
