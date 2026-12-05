class Solution:
    def maximumValueSum(self, board: List[List[int]]) -> int:
        row_best = []  # (value, row, column): the 3 best of each row
        for i, row in enumerate(board):
            for j in sorted(range(len(row)), key=lambda j: -row[j])[:3]:
                row_best.append((row[j], i, j))
        row_best.sort(key=lambda c: -c[0])  # best first
        per_col = Counter()
        cand = []
        for c in row_best:
            if per_col[c[2]] < 3:  # keep only the 3 best of each column too
                per_col[c[2]] += 1
                cand.append(c)
        best = -inf
        for a in range(min(len(cand), 13)):  # the biggest rook is among the first few
            xv, xr, xc = cand[a]
            tried = 0
            for b in range(a + 1, len(cand)):
                yv, yr, yc = cand[b]
                if yr == xr or yc == xc:
                    continue
                tried += 1
                if tried > 7:  # the middle one: among the first 7 that fit
                    break
                for zv, zr, zc in cand[b + 1:]:  # the third: the first one that fits is the best
                    if zr not in (xr, yr) and zc not in (xc, yc):
                        best = max(best, xv + yv + zv)
                        break
        return best
