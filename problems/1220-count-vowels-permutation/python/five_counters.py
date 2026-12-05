class Solution:
    def countVowelPermutation(self, n: int) -> int:
        mod = 1_000_000_007
        a = e = i = o = u = 1  # strings of the current length that end with each vowel
        for _ in range(n - 1):
            a, e, i, o, u = (
                (e + i + u) % mod,  # a may follow e, i, u
                (a + i) % mod,  # e may follow a, i
                (e + o) % mod,  # i may follow e, o
                i,  # o may follow i
                (i + o) % mod,  # u may follow i, o
            )
        return (a + e + i + o + u) % mod
