class Solution:
    def countMaxOrSubsets(self, nums: List[int]) -> int:
        target = 0
        for x in nums:
            target |= x  # OR only adds bits, so all numbers together give the maximum
        count = 0
        for mask in range(1, 1 << len(nums)):
            value = 0
            for i, x in enumerate(nums):
                if mask >> i & 1:
                    value |= x
            count += value == target
        return count
