class Solution:
    def maximumValueSum(self, board: List[List[int]]) -> int:
        row_best = []
        for i, row in enumerate(board):
            for j in sorted(range(len(row)), key=lambda j: -row[j])[:3]:
                row_best.append((row[j], i, j))
        row_best.sort(key=lambda c: -c[0])
        per_col = Counter()
        cand = []
        for c in row_best:
            if per_col[c[2]] < 3:
                per_col[c[2]] += 1
                cand.append(c)
        best = -inf
        for a in range(min(len(cand), 13)):
            xv, xr, xc = cand[a]
            tried = 0
            for b in range(a + 1, len(cand)):
                yv, yr, yc = cand[b]
                if yr == xr or yc == xc:
                    continue
                tried += 1
                if tried > 7:
                    break
                for zv, zr, zc in cand[b + 1:]:
                    if zr not in (xr, yr) and zc not in (xc, yc):
                        best = max(best, xv + yv + zv)
                        break
        return best
