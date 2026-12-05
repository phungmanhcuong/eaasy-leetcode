class Solution:
    def maxScore(self, nums: List[int]) -> int:
        m = len(nums)
        g = [[gcd(a, b) for b in nums] for a in nums]  # gcd of every pair, computed once
        best = [-1] * (1 << m)  # best[used]: highest score after pairing the numbers in `used`
        best[0] = 0
        for used in range(1 << m):
            if best[used] < 0:
                continue
            op = used.bit_count() // 2 + 1  # the number of the next operation
            free = [i for i in range(m) if not used >> i & 1]
            for a in range(len(free)):
                for b in range(a + 1, len(free)):
                    i, j = free[a], free[b]
                    nxt = used | 1 << i | 1 << j
                    best[nxt] = max(best[nxt], best[used] + op * g[i][j])
        return best[-1]
