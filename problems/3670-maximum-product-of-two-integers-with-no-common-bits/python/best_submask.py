class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        bits = max(nums).bit_length()
        full = (1 << bits) - 1
        best = [0] * (1 << bits)  # best[mask]: largest number whose bits lie inside mask
        for x in nums:
            best[x] = max(best[x], x)
        for b in range(bits):
            for mask in range(full + 1):
                if mask >> b & 1:
                    best[mask] = max(best[mask], best[mask ^ (1 << b)])  # drop bit b
        return max(x * best[full & ~x] for x in nums)  # a partner using none of x's bits
