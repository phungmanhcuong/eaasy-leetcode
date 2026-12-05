class Solution:
    def numberOfGoodSubsets(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        primes = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
        count = Counter(nums)
        ways = [0] * (1 << 10)  # ways[mask]: chosen numbers (no 1s) using exactly these primes
        ways[0] = 1
        for x in range(2, 31):
            if not count[x] or any(x % (p * p) == 0 for p in primes):
                continue  # absent, or a prime used twice (like 4 or 12)
            mask = sum(1 << i for i, p in enumerate(primes) if x % p == 0)
            for m in range((1 << 10) - 1, -1, -1):  # high to low: each value used at most once
                if m & mask == mask:
                    ways[m] = (ways[m] + ways[m ^ mask] * count[x]) % mod  # any one of its copies
        return sum(ways[1:]) * pow(2, count[1], mod) % mod  # each 1 can be added or not
