class Solution:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        res = [[]]
        new_start = 0  # where the subsets created in the previous step begin
        for i, x in enumerate(nums):
            # a repeated value may only extend the subsets that the previous copy created
            start = new_start if i > 0 and x == nums[i - 1] else 0
            new_start = len(res)
            for k in range(start, new_start):
                res.append(res[k] + [x])  # no temporary list
        return res
