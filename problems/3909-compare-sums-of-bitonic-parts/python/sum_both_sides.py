class Solution:
    def compareBitonicSums(self, nums: List[int]) -> int:
        peak = nums.index(max(nums))  # the single largest number
        up, down = sum(nums[:peak + 1]), sum(nums[peak:])  # the peak counts on both sides
        if up == down:
            return -1
        return 0 if up > down else 1
