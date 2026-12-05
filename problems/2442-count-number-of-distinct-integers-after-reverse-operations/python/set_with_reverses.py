class Solution:
    def countDistinctIntegers(self, nums: List[int]) -> int:
        return len(set(nums) | {int(str(x)[::-1]) for x in nums})  # int() drops leading zeros
