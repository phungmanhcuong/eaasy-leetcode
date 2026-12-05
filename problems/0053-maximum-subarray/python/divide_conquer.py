class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
        def solve(lo: int, hi: int) -> Tuple[int, int, int, int]:
            """For nums[lo..hi]: (total sum, best prefix sum, best suffix sum, best subarray sum)."""
            if lo == hi:
                return nums[lo], nums[lo], nums[lo], nums[lo]
            mid = (lo + hi) // 2
            a_total, a_pre, a_suf, a_best = solve(lo, mid)
            b_total, b_pre, b_suf, b_best = solve(mid + 1, hi)
            return (
                a_total + b_total,
                max(a_pre, a_total + b_pre),  # a prefix stays in the left half or covers it and continues
                max(b_suf, b_total + a_suf),  # the same for a suffix, mirrored
                max(a_best, b_best, a_suf + b_pre),  # left, right, or crossing the middle
            )

        return solve(0, len(nums) - 1)[3]
