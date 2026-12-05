class Solution:
    def numDecodings(self, s: str) -> int:
        mod = 1_000_000_007

        def single(c: str) -> int:
            """Ways to read one character as a letter."""
            if c == "*":
                return 9  # 1..9
            return 0 if c == "0" else 1

        def pair(a: str, b: str) -> int:
            """Ways to read two characters as one letter (10..26)."""
            if a == "*" and b == "*":
                return 15  # 11..19 and 21..26
            if a == "*":
                return 2 if b <= "6" else 1  # 1b always; 2b only when b <= 6
            if b == "*":
                return 9 if a == "1" else 6 if a == "2" else 0  # 11..19, or 21..26
            return 1 if 10 <= int(a + b) <= 26 else 0

        prev2 = 1  # ways for the prefix that ends two characters back (the empty prefix at first)
        prev1 = single(s[0])  # ways for the prefix that ends one character back
        for i in range(1, len(s)):
            prev2, prev1 = prev1, (prev1 * single(s[i]) + prev2 * pair(s[i - 1], s[i])) % mod
        return prev1
