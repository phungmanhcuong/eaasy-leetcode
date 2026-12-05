class Solution:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        ops = 0
        for col in zip(*grid):
            prev = col[0]
            for x in col[1:]:
                need = max(x, prev + 1)  # at least one more than the cell above
                ops += need - x
                prev = need
        return ops
