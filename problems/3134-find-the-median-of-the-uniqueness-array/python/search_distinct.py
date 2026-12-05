class Solution:
    def medianOfUniquenessArray(self, nums: List[int]) -> int:
        n = len(nums)
        need = (n * (n + 1) // 2 + 1) // 2  # the median's position (smaller middle)

        def at_most(d: int) -> int:
            """Number of subarrays with at most d different values."""
            count = Counter()
            total = left = 0
            for right, x in enumerate(nums):
                count[x] += 1
                while len(count) > d:
                    count[nums[left]] -= 1
                    if count[nums[left]] == 0:
                        del count[nums[left]]
                    left += 1
                total += right - left + 1  # every start from left to right works
            return total

        lo, hi = 1, n
        while lo < hi:
            mid = (lo + hi) // 2
            if at_most(mid) >= need:
                hi = mid
            else:
                lo = mid + 1
        return lo
