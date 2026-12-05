class Solution:
    def maxActiveSectionsAfterTrade(self, s: str) -> int:
        zeros = [len(list(g)) for c, g in groupby(s) if c == "0"]  # sizes of the 0 blocks, left to right
        gain = max((a + b for a, b in zip(zeros, zeros[1:])), default=0)  # two neighbouring 0 blocks
        return s.count("1") + gain
