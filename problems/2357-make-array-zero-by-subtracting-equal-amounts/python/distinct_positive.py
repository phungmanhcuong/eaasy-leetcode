class Solution:
    def minimumOperations(self, nums: List[int]) -> int:
        return len(set(nums) - {0})  # each distinct positive value needs one operation
