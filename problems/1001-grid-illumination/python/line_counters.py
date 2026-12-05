class Solution:
    def gridIllumination(self, n: int, lamps: List[List[int]], queries: List[List[int]]) -> List[int]:
        on = {(r, c) for r, c in lamps}  # the same lamp may be listed twice
        rows, cols = Counter(), Counter()
        diagonals, anti_diagonals = Counter(), Counter()  # r - c and r + c are constant along them
        for r, c in on:
            rows[r] += 1
            cols[c] += 1
            diagonals[r - c] += 1
            anti_diagonals[r + c] += 1
        res = []
        for r, c in queries:
            res.append(int(rows[r] > 0 or cols[c] > 0 or diagonals[r - c] > 0 or anti_diagonals[r + c] > 0))
            for nr in (r - 1, r, r + 1):  # switch off the lamps in the 3 x 3 block
                for nc in (c - 1, c, c + 1):
                    if (nr, nc) in on:
                        on.remove((nr, nc))
                        rows[nr] -= 1
                        cols[nc] -= 1
                        diagonals[nr - nc] -= 1
                        anti_diagonals[nr + nc] -= 1
        return res
