class Solution:
    def minRemovals(self, nums: List[int], target: int) -> int:
        kept = {0: 0}  # XOR -> most numbers kept so far (keep nothing gives XOR 0)
        for v in nums:
            nxt = dict(kept)  # remove v
            for x, c in kept.items():
                if nxt.get(x ^ v, -1) < c + 1:
                    nxt[x ^ v] = c + 1  # keep v
            kept = nxt
        return len(nums) - kept[target] if target in kept else -1
