class Solution:
    def reorderedPowerOf2(self, n: int) -> bool:
        signature = sorted(str(n))
        # the 30 powers of two up to 10^9; equal digit multisets also means equal lengths
        return any(sorted(str(1 << e)) == signature for e in range(30))
