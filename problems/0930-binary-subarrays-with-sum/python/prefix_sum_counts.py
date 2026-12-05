class Solution:
    def numSubarraysWithSum(self, nums: List[int], goal: int) -> int:
        seen = defaultdict(int)  # prefix sum -> how many prefixes so far have it
        seen[0] = 1  # the empty prefix
        prefix = count = 0
        for x in nums:
            prefix += x
            count += seen[prefix - goal]  # every earlier prefix with that sum starts a valid subarray
            seen[prefix] += 1
        return count
