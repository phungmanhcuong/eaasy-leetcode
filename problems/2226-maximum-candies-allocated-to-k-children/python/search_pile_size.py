class Solution:
    def maximumCandies(self, candies: List[int], k: int) -> int:
        lo, hi = 0, max(candies)
        while lo < hi:  # the largest share that k children can all get
            mid = (lo + hi + 1) // 2
            if sum(c // mid for c in candies) >= k:  # a pile can be split, never merged
                lo = mid
            else:
                hi = mid - 1
        return lo
