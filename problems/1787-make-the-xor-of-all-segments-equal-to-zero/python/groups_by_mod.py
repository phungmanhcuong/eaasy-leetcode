class Solution:
    def minChanges(self, nums: List[int], k: int) -> int:
        size = 1024  # numbers are below 2^10
        best = [inf] * size  # best[x]: fewest changes so far with the chosen group values XOR-ing to x
        best[0] = 0
        for g in range(k):
            group = nums[g::k]  # positions g, g + k, ...
            count = Counter(group)
            prev_min = min(best)
            nxt = [prev_min + len(group)] * size  # change the whole group to whatever value we need
            for x in range(size):
                for v, c in count.items():  # or keep one of the values already here
                    cand = best[x ^ v] + len(group) - c
                    if cand < nxt[x]:
                        nxt[x] = cand
            best = nxt
        return best[0]
