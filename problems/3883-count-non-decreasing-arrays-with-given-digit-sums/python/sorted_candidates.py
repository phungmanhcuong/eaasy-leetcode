class Solution:
    def countArrays(self, digitSum: List[int]) -> int:
        mod = 10**9 + 7
        by_sum = defaultdict(list)  # numbers 0..5000 by digit sum, increasing
        for v in range(5001):
            by_sum[sum(map(int, str(v)))].append(v)
        prev = by_sum[digitSum[0]]
        ways = [1] * len(prev)  # any first number works
        for s in digitSum[1:]:
            cur = by_sum[s]
            nxt, run, p = [], 0, 0  # run: ways of earlier candidates that are not larger
            for v in cur:
                while p < len(prev) and prev[p] <= v:
                    run = (run + ways[p]) % mod
                    p += 1
                nxt.append(run)
            prev, ways = cur, nxt
        return sum(ways) % mod
