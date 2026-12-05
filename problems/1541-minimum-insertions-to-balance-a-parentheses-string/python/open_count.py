class Solution:
    def minInsertions(self, s: str) -> int:
        open_ = inserts = i = 0  # open_: '(' still waiting for their '))'
        while i < len(s):
            if s[i] == "(":
                open_ += 1
                i += 1
                continue
            # a ')': it must be followed by another ')'
            if i + 1 < len(s) and s[i + 1] == ")":
                i += 2
            else:
                inserts += 1  # add the missing second ')'
                i += 1
            if open_:
                open_ -= 1
            else:
                inserts += 1  # add a '(' in front of this '))'
        return inserts + 2 * open_  # every open '(' left needs '))'
