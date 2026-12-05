class Solution:
    def maxEnvelopes(self, envelopes: List[List[int]]) -> int:
        env = sorted(envelopes)
        best = [1] * len(env)  # best[i]: longest chain whose outermost envelope is i
        for i, (w, h) in enumerate(env):
            for j in range(i):
                if env[j][0] < w and env[j][1] < h and best[j] + 1 > best[i]:
                    best[i] = best[j] + 1
        return max(best)
