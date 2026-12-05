class Solution:
    def countDifferentSubsequenceGCDs(self, nums: List[int]) -> int:
        present = set(nums)
        top = max(nums)
        count = 0
        for g in range(1, top + 1):
            gcd_all = 0  # GCD of every present multiple of g
            for m in range(g, top + 1, g):
                if m in present:
                    gcd_all = gcd(gcd_all, m)
                    if gcd_all == g:
                        break
            count += gcd_all == g  # the multiples of g together have GCD exactly g
        return count
