class Solution:
    def smallestUniqueSubarray(self, nums: List[int]) -> int:
        M1, M2, B = 10**9 + 7, 998_244_353, 100_003

        def has_unique(length: int) -> bool:
            """Does some subarray of this length appear exactly once?"""
            p1, p2 = pow(B, length, M1), pow(B, length, M2)  # to drop the left element
            count = Counter()
            h1 = h2 = 0
            for i, x in enumerate(nums):
                h1 = (h1 * B + x) % M1
                h2 = (h2 * B + x) % M2
                if i >= length:
                    h1 = (h1 - nums[i - length] * p1) % M1
                    h2 = (h2 - nums[i - length] * p2) % M2
                if i >= length - 1:
                    count[(h1, h2)] += 1
            return 1 in count.values()

        lo, hi = 1, len(nums)  # the whole array is always unique
        while lo < hi:
            mid = (lo + hi) // 2
            if has_unique(mid):
                hi = mid
            else:
                lo = mid + 1
        return lo
