class Solution:
    def findPeakGrid(self, mat: List[List[int]]) -> List[int]:
        lo, hi = 0, len(mat[0]) - 1
        while lo <= hi:
            mid = (lo + hi) // 2
            row = max(range(len(mat)), key=lambda r: mat[r][mid])  # bigger than its up and down neighbours
            left = mat[row][mid - 1] if mid > 0 else -1
            right = mat[row][mid + 1] if mid + 1 < len(mat[0]) else -1
            if left > mat[row][mid]:
                hi = mid - 1  # climbing left must end at a peak
            elif right > mat[row][mid]:
                lo = mid + 1
            else:
                return [row, mid]
