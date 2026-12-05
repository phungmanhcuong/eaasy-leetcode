class Solution:
    def maxSumDivThree(self, nums: List[int]) -> int:
        best = [0, -inf, -inf]  # best sum with remainder 0, 1, 2 (-inf: impossible)
        for x in nums:
            nxt = best[:]  # not taking x keeps the old values
            for s in best:
                if s != -inf:
                    t = s + x  # taking x moves the sum to another remainder
                    nxt[t % 3] = max(nxt[t % 3], t)
            best = nxt
        return best[0]
