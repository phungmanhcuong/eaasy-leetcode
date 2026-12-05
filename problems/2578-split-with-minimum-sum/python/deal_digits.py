class Solution:
    def splitNum(self, num: int) -> int:
        d = sorted(str(num))
        return int("".join(d[0::2])) + int("".join(d[1::2]))  # deal the digits out in turn
