class Solution:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        count = Counter()
        best = left = 0
        for right, x in enumerate(nums):
            count[x] += 1
            while count[x] > k:  # too many copies of the new number
                count[nums[left]] -= 1
                left += 1
            best = max(best, right - left + 1)
        return best
