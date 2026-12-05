class Solution:
    def magicalSum(self, m: int, k: int, nums: List[int]) -> int:
        mod = 10**9 + 7
        fact = [1] * (m + 1)
        for i in range(1, m + 1):
            fact[i] = fact[i - 1] * i % mod
        inv = [pow(f, mod - 2, mod) for f in fact]
        dp = {(0, 0, 0): 1}  # (used, carry, bits) -> total weight so far
        for x in nums:
            pw = [pow(x, c, mod) * inv[c] % mod for c in range(m + 1)]  # x^c / c!
            nxt = defaultdict(int)
            for (used, carry, bits), cur in dp.items():
                for c in range(m - used + 1):  # use this index c times
                    total = carry + c
                    nb = bits + (total & 1)  # this binary digit
                    if nb <= k:
                        key = (used + c, total >> 1, nb)  # the rest carries to the next digit
                        nxt[key] = (nxt[key] + cur * pw[c]) % mod
            dp = nxt
        ans = sum(v for (used, carry, bits), v in dp.items()
                  if used == m and bits + bin(carry).count("1") == k)  # the leftover carry adds its bits
        return ans * fact[m] % mod  # every order of the sequence
