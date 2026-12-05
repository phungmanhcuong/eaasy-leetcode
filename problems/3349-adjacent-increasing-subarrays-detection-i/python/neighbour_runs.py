class Solution:
    def hasIncreasingSubarrays(self, nums: List[int], k: int) -> bool:
        prev, cur, best = 0, 1, 0  # previous run length, current run length
        for i in range(1, len(nums) + 1):
            if i < len(nums) and nums[i] > nums[i - 1]:
                cur += 1
            else:
                best = max(best, cur // 2, min(prev, cur))  # inside one run, or across two
                prev, cur = cur, 1
        return best >= k
