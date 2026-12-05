class Solution:
    def countEffective(self, nums: List[int]) -> int:
        mod = 10**9 + 7
        total_or = 0
        for x in nums:
            total_or |= x
        bits = [i for i in range(31) if total_or >> i & 1]  # only bits of the total OR matter
        b = len(bits)
        inside = [0] * (1 << b)  # numbers whose OR-bits lie inside mask
        for x in nums:
            inside[sum(1 << t for t, bit in enumerate(bits) if x >> bit & 1)] += 1
        for t in range(b):  # sum over subsets
            for mask in range(1 << b):
                if mask >> t & 1:
                    inside[mask] += inside[mask ^ (1 << t)]
        full = (1 << b) - 1
        res = 0
        for group in range(1, full + 1):  # the set takes every holder of these bits
            ways = pow(2, inside[full ^ group], mod)  # numbers with none of these bits: free to take or leave
            res += ways if bin(group).count("1") % 2 else -ways
        return res % mod
