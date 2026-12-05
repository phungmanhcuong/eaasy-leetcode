class Solution:
    def maximumProfit(self, prices: List[int], k: int) -> int:
        none = -inf
        free = [0] + [none] * k  # free[j]: holding nothing, j trades finished
        buy = [none] * (k + 1)  # holding a bought share
        short = [none] * (k + 1)  # owing a share that was sold short
        for p in prices:
            nf, nb, ns = free[:], buy[:], short[:]
            for j in range(k):
                nb[j] = max(nb[j], free[j] - p)  # start a normal trade
                ns[j] = max(ns[j], free[j] + p)  # start a short trade
                nf[j + 1] = max(nf[j + 1], buy[j] + p, short[j] - p)  # close a trade
            free, buy, short = nf, nb, ns
        return max(0, max(free))
