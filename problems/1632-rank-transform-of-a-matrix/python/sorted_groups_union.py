class Solution:
    def matrixRankTransform(self, matrix: List[List[int]]) -> List[List[int]]:
        m, n = len(matrix), len(matrix[0])
        by_value = defaultdict(list)  # value -> its cells
        for r in range(m):
            for c in range(n):
                by_value[matrix[r][c]].append((r, c))
        row_top, col_top = [0] * m, [0] * n  # highest rank given so far in each row / column
        rank = [[0] * n for _ in range(m)]
        for value in sorted(by_value):  # smallest value first
            cells = by_value[value]
            parent = {}  # rows are r, columns are ~c (a negative id)

            def find(x):
                parent.setdefault(x, x)
                while parent[x] != x:
                    parent[x] = parent[parent[x]]
                    x = parent[x]
                return x

            for r, c in cells:  # a cell joins its row and its column: equal values there share a rank
                parent[find(r)] = find(~c)
            group_rank = defaultdict(int)
            for r, c in cells:
                g = find(r)
                group_rank[g] = max(group_rank[g], max(row_top[r], col_top[c]) + 1)  # above everything smaller
            for r, c in cells:
                rank[r][c] = row_top[r] = col_top[c] = group_rank[find(r)]
        return rank
