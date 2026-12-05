class Solution:
    def smallestDivisor(self, nums: List[int], threshold: int) -> int:
        lo, hi = 1, max(nums)  # with the largest number as divisor every quotient is 1
        while lo < hi:
            mid = (lo + hi) // 2
            if sum((x + mid - 1) // mid for x in nums) <= threshold:  # x / mid rounded up
                hi = mid  # good enough: try a smaller divisor
            else:
                lo = mid + 1
        return lo
