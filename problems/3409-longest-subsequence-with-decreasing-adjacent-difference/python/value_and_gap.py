class Solution:
    def longestSubsequence(self, nums: List[int]) -> int:
        max_v = 300
        best = [[0] * (max_v + 1) for _ in range(max_v + 1)]  # longest ending in v with last gap >= d
        seen = []
        answer = 1
        for x in nums:
            add = [0] * (max_v + 1)  # a new subsequence ending in x with last gap exactly d
            for v in seen:
                d = abs(x - v)
                add[d] = max(add[d], best[v][d] + 1)  # the previous gap must be >= d
            run = 1  # x alone counts for every gap
            row = best[x]
            for d in range(max_v, -1, -1):
                run = max(run, add[d])  # suffix maximum: last gap >= d
                if run > row[d]:
                    row[d] = run
            answer = max(answer, row[0])
            if x not in seen:
                seen.append(x)
        return answer
