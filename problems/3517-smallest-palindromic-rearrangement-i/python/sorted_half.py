class Solution:
    def smallestPalindrome(self, s: str) -> str:
        n = len(s)
        half = "".join(sorted(s[:n // 2]))  # the smallest first half
        middle = s[n // 2] if n % 2 else ""  # the middle letter stays
        return half + middle + half[::-1]
