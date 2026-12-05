class Solution:
    def bowlSubarrays(self, nums: List[int]) -> int:
        stack, count = [], 0  # stack: indexes with values going down
        for j, x in enumerate(nums):
            while stack and nums[stack[-1]] < x:
                i = stack.pop()  # everything between i and j is smaller than nums[i]
                if j - i >= 2:
                    count += 1
            if stack and j - stack[-1] >= 2:
                count += 1  # the bigger number on top: everything between is smaller than x
            stack.append(j)
        return count
