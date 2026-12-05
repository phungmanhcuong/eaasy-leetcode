class Solution:
    def threeSumClosest(self, nums: List[int], target: int) -> int:
        nums.sort()
        n = len(nums)
        best = nums[0] + nums[1] + nums[2]
        for i in range(n - 2):
            lo, hi = i + 1, n - 1
            while lo < hi:
                total = nums[i] + nums[lo] + nums[hi]
                if total == target:
                    return total  # distance 0 cannot be beaten
                if abs(total - target) < abs(best - target):
                    best = total
                if total < target:
                    lo += 1
                else:
                    hi -= 1
        return best
