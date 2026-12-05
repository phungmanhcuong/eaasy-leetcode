class Solution:
    def partitionDisjoint(self, nums: List[int]) -> int:
        left_max = seen_max = nums[0]  # maximum of the fixed left part; maximum of everything scanned
        cut = 0  # last index of the left part
        for i, x in enumerate(nums):
            seen_max = max(seen_max, x)
            if x < left_max:
                cut = i  # this element must belong to the left part: extend it up to here
                left_max = seen_max  # everything scanned is now on the left
        return cut + 1
