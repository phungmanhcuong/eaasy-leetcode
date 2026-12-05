class Solution:
    def countSubMultisets(self, nums: List[int], l: int, r: int) -> int:
        mod = 1_000_000_007
        count = Counter(nums)
        top = min(r, sum(nums))
        ways = [1] + [0] * top  # ways[s]: multisets (of values seen so far) with sum s
        for v, c in count.items():
            if v == 0:
                continue  # zeros are handled at the end
            nxt = ways[:]
            for s in range(v, top + 1):
                nxt[s] += nxt[s - v]  # ways[s] + ways[s - v] + ways[s - 2v] + ...
                if s >= (c + 1) * v:
                    nxt[s] -= ways[s - (c + 1) * v]  # drop the term that uses c + 1 copies
                nxt[s] %= mod
            ways = nxt
        return sum(ways[l:top + 1]) * (count[0] + 1) % mod  # take 0, 1, ..., all zeros
