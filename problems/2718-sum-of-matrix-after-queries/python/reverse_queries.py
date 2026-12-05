class Solution:
    def matrixSumQueries(self, n: int, queries: List[List[int]]) -> int:
        rows_done, cols_done = set(), set()
        total = 0
        for kind, idx, val in reversed(queries):  # the last write wins, so go backwards
            if kind == 0 and idx not in rows_done:
                rows_done.add(idx)
                total += val * (n - len(cols_done))  # only the columns no later query has written
            elif kind == 1 and idx not in cols_done:
                cols_done.add(idx)
                total += val * (n - len(rows_done))
        return total
