class Solution:
    def repeatedSubstringPattern(self, s: str) -> bool:
        # drop the first and last character so that the two trivial occurrences (at 0 and at n) are destroyed
        return s in (s + s)[1:-1]
