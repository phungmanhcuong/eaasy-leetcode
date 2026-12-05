class Solution:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        m, n = len(img), len(img[0])
        res = [[0] * n for _ in range(m)]  # a separate output: the averages must use the original values
        for r in range(m):
            for c in range(n):
                block = [img[i][j]
                         for i in range(max(0, r - 1), min(m, r + 2))
                         for j in range(max(0, c - 1), min(n, c + 2))]
                res[r][c] = sum(block) // len(block)
        return res
