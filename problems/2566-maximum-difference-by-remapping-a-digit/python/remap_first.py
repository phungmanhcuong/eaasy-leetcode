class Solution:
    def minMaxDifference(self, num: int) -> int:
        s = str(num)
        grow = next((c for c in s if c != "9"), "9")  # the leftmost digit that can still grow
        return int(s.replace(grow, "9")) - int(s.replace(s[0], "0"))  # the leading digit drops to 0
