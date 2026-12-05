class Solution:
    def licenseKeyFormatting(self, s: str, k: int) -> str:
        res = []
        in_group = 0  # characters written in the current group
        for c in reversed(s):
            if c == "-":
                continue
            if in_group == k:  # the group is full and another character follows: close it
                res.append("-")
                in_group = 0
            res.append(c.upper())
            in_group += 1
        return "".join(reversed(res))
