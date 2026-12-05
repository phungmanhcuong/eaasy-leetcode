class Solution:
    def countValidPrefixes(self, s: str) -> int:
        diff = count = 0  # diff: 1s minus 0s so far
        for c in s:
            diff += 1 if c == "1" else -1
            if abs(diff) <= 1:
                count += 1  # counts differ by at most 1: they can alternate
        return count
