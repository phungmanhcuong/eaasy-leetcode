class Solution:
    def nextGreaterElements(self, nums: List[int]) -> List[int]:
        n = len(nums)
        res = [-1] * n
        stack = []  # indices still waiting for a greater value
        for k in range(2 * n):  # the second lap lets late elements look at the beginning
            i = k % n
            while stack and nums[stack[-1]] < nums[i]:
                res[stack.pop()] = nums[i]
            if k < n:
                stack.append(i)  # each index is pushed once; in the second lap we only resolve
        return res
