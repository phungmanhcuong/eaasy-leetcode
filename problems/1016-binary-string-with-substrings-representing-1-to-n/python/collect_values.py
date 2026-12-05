class Solution:
    def queryString(self, s: str, n: int) -> bool:
        found = set()
        for i, c in enumerate(s):
            if c == "0":
                continue  # a binary representation starts with 1
            value = 0
            for j in range(i, len(s)):
                value = value * 2 + (s[j] == "1")
                if value > n:
                    break  # longer substrings from here are larger still
                found.add(value)
        return len(found) == n  # n distinct values inside [1, n]: all of them
