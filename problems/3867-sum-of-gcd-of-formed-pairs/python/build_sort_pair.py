class Solution:
    def gcdSum(self, nums: List[int]) -> int:
        g, mx = [], 0
        for x in nums:
            mx = max(mx, x)  # running maximum
            g.append(gcd(x, mx))
        g.sort()
        return sum(gcd(g[i], g[-1 - i]) for i in range(len(g) // 2))  # smallest with largest
