class Solution:
    def isArraySpecial(self, nums: List[int], queries: List[List[int]]) -> List[bool]:
        bad = [0] * len(nums)  # bad[i]: bad pairs among (0,1), ..., (i-1, i)
        for i in range(1, len(nums)):
            bad[i] = bad[i - 1] + (nums[i] % 2 == nums[i - 1] % 2)
        return [bad[to] - bad[frm] == 0 for frm, to in queries]  # no bad pair inside the range
