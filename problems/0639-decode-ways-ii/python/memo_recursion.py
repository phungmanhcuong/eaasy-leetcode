class Solution:
    def numDecodings(self, s: str) -> int:
        mod = 1_000_000_007
        n = len(s)

        def single(c: str) -> int:
            if c == "*":
                return 9
            return 0 if c == "0" else 1

        def pair(a: str, b: str) -> int:
            if a == "*" and b == "*":
                return 15
            if a == "*":
                return 2 if b <= "6" else 1
            if b == "*":
                return 9 if a == "1" else 6 if a == "2" else 0
            return 1 if 10 <= int(a + b) <= 26 else 0

        @cache
        def ways(i: int) -> int:
            """Ways to decode the suffix that starts at i."""
            if i == n:
                return 1
            res = single(s[i]) * ways(i + 1)
            if i + 1 < n:
                res += pair(s[i], s[i + 1]) * ways(i + 2)
            return res % mod

        return ways(0)
