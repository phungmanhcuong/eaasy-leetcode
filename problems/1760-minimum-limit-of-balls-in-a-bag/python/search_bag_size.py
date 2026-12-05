class Solution:
    def minimumSize(self, nums: List[int], maxOperations: int) -> int:
        lo, hi = 1, max(nums)  # the smallest "largest bag" that is reachable
        while lo < hi:
            mid = (lo + hi) // 2
            if sum((x - 1) // mid for x in nums) <= maxOperations:  # cuts needed to get every bag <= mid
                hi = mid
            else:
                lo = mid + 1
        return lo
