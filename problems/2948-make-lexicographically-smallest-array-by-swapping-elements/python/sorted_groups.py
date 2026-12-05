class Solution:
    def lexicographicallySmallestArray(self, nums: List[int], limit: int) -> List[int]:
        order = sorted(range(len(nums)), key=lambda i: nums[i])  # indexes by value
        res = [0] * len(nums)
        start = 0
        for i in range(1, len(nums) + 1):
            if i == len(nums) or nums[order[i]] - nums[order[i - 1]] > limit:  # a big gap ends the group
                group = order[start:i]
                for pos, idx in zip(sorted(group), group):
                    res[pos] = nums[idx]  # smallest value to the leftmost spot
                start = i
        return res
