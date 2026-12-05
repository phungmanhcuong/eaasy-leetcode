class Solution:
    def countValidSelections(self, nums: List[int]) -> int:
        total = sum(nums)
        left = count = 0  # left: sum of everything before i
        for x in nums:
            if x == 0:
                right = total - left
                if left == right:
                    count += 2  # both directions work
                elif abs(left - right) == 1:
                    count += 1  # only the direction towards the bigger side
            left += x
        return count
