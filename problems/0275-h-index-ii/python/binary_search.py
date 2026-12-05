class Solution:
    def hIndex(self, citations: List[int]) -> int:
        n = len(citations)
        lo, hi = 0, n  # first index i with citations[i] >= n - i; n when there is none
        while lo < hi:
            mid = (lo + hi) // 2
            if citations[mid] >= n - mid:
                hi = mid  # the n - mid papers from mid on all have at least n - mid citations
            else:
                lo = mid + 1
        return n - lo
