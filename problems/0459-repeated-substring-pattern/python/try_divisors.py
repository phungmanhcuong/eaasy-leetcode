class Solution:
    def repeatedSubstringPattern(self, s: str) -> bool:
        n = len(s)
        for length in range(1, n // 2 + 1):  # length of the repeated block
            if n % length == 0 and s[:length] * (n // length) == s:
                return True
        return False
