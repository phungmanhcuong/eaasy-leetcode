class Solution:
    def countOfPairs(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        ways = [1] * (nums[0] + 1)
        for prev, cur in zip(nums, nums[1:]):
            pre = [0] + list(accumulate(ways))
            rise = max(0, cur - prev)
            ways = [pre[min(v - rise, prev) + 1] % mod if v >= rise else 0 for v in range(cur + 1)]
        return sum(ways) % mod
