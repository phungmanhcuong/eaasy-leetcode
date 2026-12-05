class Solution:
    def maxIncreasingGroups(self, usageLimits: List[int]) -> int:
        total = groups = 0  # uses available from the numbers seen so far
        for limit in sorted(usageLimits):
            total += limit
            if total >= (groups + 1) * (groups + 2) // 2:
                groups += 1  # enough uses for groups of sizes 1..groups+1
        return groups
