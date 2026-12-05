class Solution:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        m = len(grid)
        best = [0] * 10  # best total so far if the previous column became value v
        for c, col in enumerate(zip(*grid)):
            have = Counter(col)
            # change every cell that is not v; the previous column must use a different value
            best = [min(best[u] for u in range(10) if u != v or c == 0) + (m - have[v]) for v in range(10)]
        return min(best)
