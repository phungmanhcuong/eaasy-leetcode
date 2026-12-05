class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        return sum(nums) % k  # each operation takes 1 off the sum
