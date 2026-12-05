class Solution:
    def countHillValley(self, nums: List[int]) -> int:
        runs = [x for i, x in enumerate(nums) if i == 0 or x != nums[i - 1]]  # one number per run of equals
        return sum(1 for a, b, c in zip(runs, runs[1:], runs[2:]) if (b > a and b > c) or (b < a and b < c))
