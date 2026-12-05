class Solution:
    def sumOfPowers(self, nums: List[int], k: int) -> int:
        mod = 1_000_000_007
        a = sorted(nums)
        n = len(a)

        def count_at_least(d: int) -> int:
            """Number of k-subsequences of a whose neighbouring gaps are all at least d."""
            pre = [[0] * (k + 1)]  # pre[i][j]: j chosen numbers, the last one among a[0..i-1]
            p = 0  # a[0..p-1] are at least d below a[i]
            for i in range(n):
                while p < i and a[i] - a[p] >= d:
                    p += 1
                ways = [0] * (k + 1)
                ways[1] = 1
                for j in range(2, k + 1):
                    ways[j] = pre[p][j - 1]  # the previous number is any a[q] with q < p
                pre.append([(pre[i][j] + ways[j]) % mod for j in range(k + 1)])
            return pre[n][k]

        gaps = sorted({0} | {a[j] - a[i] for i in range(n) for j in range(i + 1, n)})  # possible smallest gaps
        answer = 0
        for prev, d in zip(gaps, gaps[1:]):
            answer = (answer + (d - prev) * count_at_least(d)) % mod  # each such subsequence adds d - prev
        return answer
