class Solution:
    def strStr(self, haystack: str, needle: str) -> int:
        n, m = len(haystack), len(needle)
        for start in range(n - m + 1):
            if haystack.startswith(needle, start):  # compares in place; a slice would copy m characters
                return start
        return -1
