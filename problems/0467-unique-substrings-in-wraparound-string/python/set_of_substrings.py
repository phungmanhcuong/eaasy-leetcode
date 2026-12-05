class Solution:
    def findSubstringInWraproundString(self, s: str) -> int:
        found = set()
        for start in range(len(s)):
            for end in range(start, len(s)):
                if end > start and (ord(s[end]) - ord(s[end - 1])) % 26 != 1:
                    break  # the run from `start` ends here
                found.add(s[start:end + 1])
        return len(found)
