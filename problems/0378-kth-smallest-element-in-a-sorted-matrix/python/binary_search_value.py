class Solution:
    def kthSmallest(self, matrix: List[List[int]], k: int) -> int:
        n = len(matrix)

        def count_at_most(value: int) -> int:
            """Number of entries <= value: walk a staircase from the bottom-left corner."""
            row, col, count = n - 1, 0, 0
            while row >= 0 and col < n:
                if matrix[row][col] <= value:
                    count += row + 1  # this cell and everything above it in the column
                    col += 1
                else:
                    row -= 1
            return count

        lo, hi = matrix[0][0], matrix[-1][-1]
        while lo < hi:  # smallest value v with count(<= v) >= k
            mid = (lo + hi) // 2  # floor division: rounds down for negative numbers too
            if count_at_most(mid) >= k:
                hi = mid
            else:
                lo = mid + 1
        return lo
