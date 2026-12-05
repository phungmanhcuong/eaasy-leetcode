class Solution:
    def maxDiff(self, num: int) -> int:
        s = str(num)
        # largest: the first digit that is not 9 becomes 9, everywhere
        high = next((s.replace(c, "9") for c in s if c != "9"), s)
        # smallest: a leading digit above 1 becomes 1; otherwise a later digit above 1 becomes 0
        if s[0] != "1":
            low = s.replace(s[0], "1")
        else:
            # the 1s cannot change: they include the first digit
            low = next((s.replace(c, "0") for c in s[1:] if c not in "01"), s)
        return int(high) - int(low)
