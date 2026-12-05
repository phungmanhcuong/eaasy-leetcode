class Solution:
    def processStr(self, s: str) -> str:
        res = ""
        for c in s:
            if c == "*":
                res = res[:-1]  # remove the last letter (nothing if empty)
            elif c == "#":
                res += res  # add a copy of itself
            elif c == "%":
                res = res[::-1]
            else:
                res += c
        return res
