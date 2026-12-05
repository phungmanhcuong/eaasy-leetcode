class Solution:
    def numDecodings(self, s: str) -> int:
        prev2 = 1  # ways to decode the first i - 2 characters (the empty prefix has one way)
        prev1 = 0 if s[0] == "0" else 1  # ways to decode the first i - 1 characters
        for i in range(2, len(s) + 1):
            cur = 0
            if s[i - 1] != "0":
                cur += prev1  # the last digit alone is a letter (1..9)
            if 10 <= int(s[i - 2:i]) <= 26:
                cur += prev2  # the last two digits together are a letter (10..26)
            prev2, prev1 = prev1, cur
        return prev1
