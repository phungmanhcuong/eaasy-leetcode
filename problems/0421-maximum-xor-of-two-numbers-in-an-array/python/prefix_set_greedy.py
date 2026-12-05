class Solution:
    def findMaximumXOR(self, nums: List[int]) -> int:
        best = 0
        mask = 0
        for bit in range(30, -1, -1):
            mask |= 1 << bit  # look at the top bits down to `bit`
            prefixes = {x & mask for x in nums}
            candidate = best | (1 << bit)  # can this bit be 1 as well?
            if any(p ^ candidate in prefixes for p in prefixes):  # p ^ q == candidate for some prefix q
                best = candidate
        return best
