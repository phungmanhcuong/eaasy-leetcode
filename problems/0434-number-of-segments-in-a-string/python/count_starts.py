class Solution:
    def countSegments(self, s: str) -> int:
        count = 0
        for i, c in enumerate(s):
            # a segment starts at a non-space character that is first in the string or follows a space
            if c != " " and (i == 0 or s[i - 1] == " "):
                count += 1
        return count
