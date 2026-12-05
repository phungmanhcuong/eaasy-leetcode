class Solution:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        ones = nums.count(1)
        if ones:
            return n - ones  # each other number takes one step next to a 1
        shortest = inf
        for i in range(n):
            g = 0
            for j in range(i, n):
                g = gcd(g, nums[j])
                if g == 1:
                    shortest = min(shortest, j - i + 1)
                    break
        if shortest == inf:
            return -1  # the gcd of everything is above 1: 1 can never appear
        return (shortest - 1) + (n - 1)  # make one 1, then turn the rest into 1s
