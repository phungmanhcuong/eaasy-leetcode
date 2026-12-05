class Solution:
    def numDecodings(self, s: str) -> int:
        @cache
        def ways(i: int) -> int:
            """Number of ways to decode s[i:]."""
            if i == len(s):
                return 1  # everything is decoded: one complete way
            if s[i] == "0":
                return 0  # no letter starts with 0
            res = ways(i + 1)  # take one digit
            if i + 1 < len(s) and (s[i] == "1" or (s[i] == "2" and s[i + 1] <= "6")):
                res += ways(i + 2)  # take two digits
            return res

        return ways(0)
