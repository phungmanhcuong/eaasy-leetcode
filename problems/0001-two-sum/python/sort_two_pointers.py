class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        # sort the positions by value, so the original indices survive the sort
        order = sorted(range(len(nums)), key=lambda i: nums[i])
        lo, hi = 0, len(nums) - 1
        while lo < hi:
            total = nums[order[lo]] + nums[order[hi]]
            if total == target:
                return [order[lo], order[hi]]
            if total < target:
                lo += 1  # only a larger left value can reach the target
            else:
                hi -= 1  # only a smaller right value can reach the target
        return []
