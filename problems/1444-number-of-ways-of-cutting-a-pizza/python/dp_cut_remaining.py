class Solution:
    def ways(self, pizza: List[str], k: int) -> int:
        mod = 1_000_000_007
        rows, cols = len(pizza), len(pizza[0])
        apples = [[0] * (cols + 1) for _ in range(rows + 1)]  # apples in the piece from (r, c) to the corner
        for r in range(rows - 1, -1, -1):
            for c in range(cols - 1, -1, -1):
                apples[r][c] = (pizza[r][c] == "A") + apples[r + 1][c] + apples[r][c + 1] - apples[r + 1][c + 1]
        # ways to cut the piece from (r, c) into the pieces still needed; one piece: it just needs an apple
        ways = [[1 if apples[r][c] else 0 for c in range(cols)] for r in range(rows)]
        for _ in range(k - 1):
            nxt = [[0] * cols for _ in range(rows)]
            for r in range(rows):
                for c in range(cols):
                    total = 0
                    for nr in range(r + 1, rows):  # horizontal cut: give away rows r .. nr - 1
                        if apples[r][c] - apples[nr][c] > 0:
                            total += ways[nr][c]
                    for nc in range(c + 1, cols):  # vertical cut: give away columns c .. nc - 1
                        if apples[r][c] - apples[r][nc] > 0:
                            total += ways[r][nc]
                    nxt[r][c] = total % mod
            ways = nxt
        return ways[0][0]
