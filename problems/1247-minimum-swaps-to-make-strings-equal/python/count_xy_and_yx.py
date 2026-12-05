class Solution:
    def minimumSwap(self, s1: str, s2: str) -> int:
        xy = sum(a == "x" and b == "y" for a, b in zip(s1, s2))  # x in s1, y in s2
        yx = sum(a == "y" and b == "x" for a, b in zip(s1, s2))
        if (xy + yx) % 2:
            return -1  # the total numbers of x cannot be split evenly
        # two xy mismatches (or two yx) are fixed by one swap; a remaining xy + yx pair needs two
        return xy // 2 + yx // 2 + 2 * (xy % 2)
