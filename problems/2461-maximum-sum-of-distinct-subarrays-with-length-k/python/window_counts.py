class Solution:
    def maximumSubarraySum(self, nums: List[int], k: int) -> int:
        count = Counter()
        total = best = 0
        for i, x in enumerate(nums):
            count[x] += 1
            total += x
            if i >= k:  # the number at i - k leaves the window
                out = nums[i - k]
                total -= out
                count[out] -= 1
                if count[out] == 0:
                    del count[out]
            if i >= k - 1 and len(count) == k:  # k different values
                best = max(best, total)
        return best
