class Solution:
    def canAliceWin(self, nums: List[int]) -> bool:
        single = sum(x for x in nums if x < 10)
        double = sum(nums) - single
        return single != double  # Alice picks whichever group is bigger
