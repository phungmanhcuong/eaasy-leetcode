class Solution:
    def countValidStrings(self, n: int, k: int) -> int:
        mod = 10**9 + 7
        q, longer = divmod(n, k)  # every chain has q or q + 1 positions; `longer` chains have q + 1
        long_chain = 26 * pow(25, q, mod) % mod  # 26 for its first letter, 25 for each next
        short_chain = 26 * pow(25, q - 1, mod) % mod
        return pow(long_chain, longer, mod) * pow(short_chain, k - longer, mod) % mod
