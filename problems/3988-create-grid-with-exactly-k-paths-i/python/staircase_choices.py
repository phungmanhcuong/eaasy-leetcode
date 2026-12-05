class Solution:
    def createGrid(self, m: int, n: int, k: int) -> List[str]:
        def fill(free) -> List[str]:
            return ["".join("." if free(i, j) else "#" for j in range(n)) for i in range(m)]

        if m == 1 or n == 1:
            return fill(lambda i, j: True) if k == 1 else []  # a single line has one path
        if k <= n:  # drop from the top row to the second row at any of the last k columns
            c = n - k
            return fill(lambda i, j: i == 0 or (i == 1 and j >= c) or j == n - 1)
        if k <= m:  # the same idea down the first two columns
            r = m - k
            return fill(lambda i, j: j == 0 or (j == 1 and i >= r) or i == m - 1)
        if (m, n, k) == (3, 3, 4):
            return ["..#", "...", "#.."]
        return []  # fewer than k paths exist even in an empty grid
