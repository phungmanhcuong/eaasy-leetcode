class Solution:
    def numGoodSubarrays(self, nums: List[int], k: int) -> int:
        seen = Counter({0: 1})  # prefix remainder -> how many prefixes
        prefix = total = 0
        for x in nums:
            prefix = (prefix + x) % k
            total += seen[prefix]  # subarrays ending here with sum divisible by k
            seen[prefix] += 1
        for value, group in groupby(nums):  # remove repeats inside runs of equal numbers
            run = len(list(group))
            total -= sum(run - length for length in range(1, run + 1) if length * value % k == 0)
        return total
