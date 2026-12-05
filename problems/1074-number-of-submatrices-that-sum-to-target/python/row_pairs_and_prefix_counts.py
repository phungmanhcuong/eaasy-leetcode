class Solution:
    def numSubmatrixSumTarget(self, matrix: List[List[int]], target: int) -> int:
        rows, cols = len(matrix), len(matrix[0])
        total = 0
        for top in range(rows):
            column = [0] * cols  # column[c]: sum of matrix[top..bottom][c]
            for bottom in range(top, rows):
                for c, x in enumerate(matrix[bottom]):
                    column[c] += x
                # one-dimensional problem: subarrays of `column` with sum `target`
                seen = defaultdict(int)
                seen[0] = 1
                prefix = 0
                for x in column:
                    prefix += x
                    total += seen[prefix - target]
                    seen[prefix] += 1
        return total
