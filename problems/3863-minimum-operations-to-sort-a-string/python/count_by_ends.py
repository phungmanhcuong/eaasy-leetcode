class Solution:
    def minOperations(self, s: str) -> int:
        if list(s) == sorted(s):
            return 0
        if len(s) == 2:
            return -1  # only single letters can be sorted, which changes nothing
        lo, hi = min(s), max(s)
        if s[0] == lo or s[-1] == hi:
            return 1  # sort everything except that end
        if lo in s[:-1] or hi in s[1:]:
            return 2  # bring it to its end first, then sort the rest
        return 3
