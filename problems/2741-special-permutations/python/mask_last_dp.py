class Solution:
    def specialPerm(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        n = len(nums)
        ways = [[0] * n for _ in range(1 << n)]  # ways[mask][last]
        for i in range(n):
            ways[1 << i][i] = 1
        for mask in range(1, 1 << n):
            for last in range(n):
                w = ways[mask][last]
                if not w:
                    continue
                for nxt in range(n):
                    if not mask >> nxt & 1 and (nums[nxt] % nums[last] == 0 or nums[last] % nums[nxt] == 0):
                        m2 = mask | 1 << nxt  # neighbours divide one another
                        ways[m2][nxt] = (ways[m2][nxt] + w) % mod
        return sum(ways[(1 << n) - 1]) % mod
