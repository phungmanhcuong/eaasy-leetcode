class Solution:
    def minOperations(self, nums: List[int], target: List[int]) -> int:
        return len({x for x, t in zip(nums, target) if x != t})  # one operation per value that is wrong somewhere
