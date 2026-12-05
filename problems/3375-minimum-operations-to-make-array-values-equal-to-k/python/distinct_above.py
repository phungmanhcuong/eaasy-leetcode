class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        if min(nums) < k:
            return -1  # values can only go down
        return len({x for x in nums if x > k})  # one operation per different value above k
