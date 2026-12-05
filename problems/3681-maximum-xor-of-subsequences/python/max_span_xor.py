class Solution:
    def maxXorSubsequences(self, nums: List[int]) -> int:
        basis = []
        for x in nums:
            for b in basis:
                x = min(x, x ^ b)  # reduce by what we have
            if x:
                basis.append(x)  # a new independent direction
                basis.sort(reverse=True)
        best = 0
        for b in basis:
            best = max(best, best ^ b)  # turn on the highest bits we can
        return best
