class Solution:
    def sellingWood(self, m: int, n: int, prices: List[List[int]]) -> int:
        best = [[0] * (n + 1) for _ in range(m + 1)]  # best[h][w]: most money for an h x w piece
        for h, w, price in prices:
            best[h][w] = max(best[h][w], price)  # sell it whole
        for h in range(1, m + 1):
            for w in range(1, n + 1):
                for a in range(1, h // 2 + 1):
                    best[h][w] = max(best[h][w], best[a][w] + best[h - a][w])  # a horizontal cut
                for b in range(1, w // 2 + 1):
                    best[h][w] = max(best[h][w], best[h][b] + best[h][w - b])  # a vertical cut
        return best[m][n]
