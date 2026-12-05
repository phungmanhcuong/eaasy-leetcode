class Solution:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        m, n = len(str1), len(str2)
        for length in range(min(m, n), 0, -1):
            if m % length or n % length:
                continue
            candidate = str1[:length]
            if candidate * (m // length) == str1 and candidate * (n // length) == str2:
                return candidate  # the first hit from the top is the longest
        return ""
