class Solution:
    def maxScore(self, grid: List[List[int]]) -> int:
        m = len(grid)
        rows_with = defaultdict(list)  # value -> rows that contain it
        for i, row in enumerate(grid):
            for v in set(row):
                rows_with[v].append(i)
        best = {0: 0}  # rows used (as a mask) -> top score
        for v, rows in rows_with.items():  # each value is used at most once
            nxt = dict(best)  # skipping v is always allowed
            for mask, score in best.items():
                for r in rows:
                    if not mask >> r & 1:  # take v from a free row
                        nm = mask | 1 << r
                        nxt[nm] = max(nxt.get(nm, -1), score + v)
            best = nxt
        return max(best.values())
