class Solution:
    def squareFreeSubsets(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        primes = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
        ways = [1] + [0] * ((1 << 10) - 1)  # ways[mask]: subsets whose product uses exactly these primes
        for x in nums:
            if any(x % (p * p) == 0 for p in primes):
                continue  # like 4, 8, 9, 12: never usable
            mask = sum(1 << i for i, p in enumerate(primes) if x % p == 0)
            for m in range((1 << 10) - 1, -1, -1):  # high to low: use x at most once
                if m & mask == mask:
                    ways[m] = (ways[m] + ways[m ^ mask]) % mod
        return (sum(ways) - 1) % mod  # without the empty subset
