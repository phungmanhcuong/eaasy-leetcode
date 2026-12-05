class Solution:
    def kWeakestRows(self, mat: List[List[int]], k: int) -> List[int]:
        def soldiers(row: List[int]) -> int:
            lo, hi = 0, len(row)  # soldiers (1s) come first: find the first 0
            while lo < hi:
                mid = (lo + hi) // 2
                if row[mid] == 1:
                    lo = mid + 1
                else:
                    hi = mid
            return lo

        return sorted(range(len(mat)), key=lambda r: (soldiers(mat[r]), r))[:k]
