class Solution:
    def maxNonOverlapping(self, nums: List[int], target: int) -> int:
        seen = {0}  # prefix sums since the last chosen subarray
        prefix = count = 0
        for x in nums:
            prefix += x
            if prefix - target in seen:
                count += 1  # a subarray with sum target ends here: take it (it ends as early as possible)
                seen = set()  # later subarrays must start after this one
                prefix = 0
            seen.add(prefix)
        return count
