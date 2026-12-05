class Solution:
    def numSub(self, s: str) -> int:
        total = run = 0
        for c in s:
            run = run + 1 if c == "1" else 0
            total += run  # substrings of ones that end here: lengths 1 .. run
        return total % 1_000_000_007
