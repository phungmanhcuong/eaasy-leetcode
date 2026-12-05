class Solution:
    def minOperations(self, nums: List[int]) -> int:
        ops = prev = 0  # prev: the value the previous number ended with
        for x in nums:
            need = max(x, prev + 1)  # as small as allowed: leaves the most room later
            ops += need - x
            prev = need
        return ops
