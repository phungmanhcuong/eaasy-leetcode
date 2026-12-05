class Solution:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:
        n = len(floor)
        nxt = [0] * (numCarpets + 1)  # row i + 1 of the table: white tiles left in floor[i+1:]
        rows = [None] * (n + 1)
        rows[n] = nxt
        for i in range(n - 1, -1, -1):
            white = floor[i] == "1"
            after = rows[min(n, i + carpetLen)]  # where a carpet starting at i ends
            cur = [rows[i + 1][0] + white]
            for j in range(1, numCarpets + 1):
                cur.append(min(rows[i + 1][j] + white, after[j - 1]))  # leave tile i, or put a carpet here
            rows[i] = cur
        return rows[0][numCarpets]
