class Solution:
    def minimumTime(self, s: str) -> int:
        n = len(s)
        left = 0  # cheapest cost to clean cars 0..i (from the left end, or one by one)
        best = n  # remove everything from the right end
        for i, c in enumerate(s):
            if c == "1":
                left = min(i + 1, left + 2)  # remove all of 0..i from the left, or this car alone
            best = min(best, left + (n - 1 - i))  # everything after i goes from the right end
        return best
