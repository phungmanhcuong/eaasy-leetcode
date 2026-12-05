class Solution:
    def minAddToMakeValid(self, s: str) -> int:
        open_count = added = 0  # '(' waiting for a partner; '(' to insert for unmatched ')'
        for c in s:
            if c == "(":
                open_count += 1
            elif open_count:
                open_count -= 1
            else:
                added += 1
        return added + open_count  # every '(' left over needs a ')'
