class Solution:
    def countPartitions(self, nums: List[int], k: int) -> int:
        mod = 1_000_000_007
        if sum(nums) < 2 * k:
            return 0  # the two groups cannot both reach k
        ways = [1] + [0] * (k - 1)  # ways[s]: subsets with sum exactly s (only sums below k matter)
        for x in nums:
            for s in range(k - 1, x - 1, -1):
                ways[s] = (ways[s] + ways[s - x]) % mod
        small = sum(ways) % mod  # subsets whose sum is below k
        # a bad split has one small group; since the total is >= 2k, the other group is not small
        return (pow(2, len(nums), mod) - 2 * small) % mod
