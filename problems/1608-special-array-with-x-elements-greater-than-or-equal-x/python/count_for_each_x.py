class Solution:
    def specialArray(self, nums: List[int]) -> int:
        for x in range(len(nums) + 1):  # x cannot be more than the number of elements
            if sum(v >= x for v in nums) == x:
                return x
        return -1
