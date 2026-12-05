class Solution:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        best_gain = 0
        for v in set(nums) - {k}:
            cur = 0  # Kadane: best subarray of +1 (v) and -1 (k) ending here
            for x in nums:
                cur = max(0, cur + (x == v) - (x == k))
                best_gain = max(best_gain, cur)
        return nums.count(k) + best_gain
