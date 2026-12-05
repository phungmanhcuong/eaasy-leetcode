class Solution:
    def rangeSum(self, nums: List[int], n: int, left: int, right: int) -> int:
        sums = sorted(s for i in range(n) for s in accumulate(nums[i:]))  # every sum of nums[i..j]
        return sum(sums[left - 1 : right]) % 1_000_000_007  # positions are counted from 1
