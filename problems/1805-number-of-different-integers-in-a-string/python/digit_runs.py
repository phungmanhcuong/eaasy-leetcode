class Solution:
    def numDifferentIntegers(self, word: str) -> int:
        runs = "".join(c if c.isdigit() else " " for c in word).split()  # runs of digits
        return len({r.lstrip("0") or "0" for r in runs})  # "001" and "1" are the same number
