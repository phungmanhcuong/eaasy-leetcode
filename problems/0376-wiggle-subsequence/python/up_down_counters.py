class Solution:
    def wiggleMaxLength(self, nums: List[int]) -> int:
        up = down = 1  # longest wiggle subsequence so far whose last step is a rise / a fall
        for prev, cur in zip(nums, nums[1:]):
            if cur > prev:
                up = down + 1  # a rise extends a sequence that ended with a fall
            elif cur < prev:
                down = up + 1  # a fall extends a sequence that ended with a rise
        return max(up, down)
