class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        seen = defaultdict(int)  # prefix sum -> number of earlier prefixes with that sum
        seen[0] = 1  # the empty prefix
        prefix = 0
        count = 0
        for x in nums:
            prefix += x
            # a subarray ending here sums to k exactly when it starts after a prefix with sum prefix - k
            count += seen[prefix - k]
            seen[prefix] += 1
        return count
