class Solution:
    def countValidSubstrings(self, s: str) -> int:
        total, last_start = 0, -1  # start of the latest "abc" fully inside s[:r + 1]
        for r in range(len(s)):
            if r >= 2 and s[r - 2:r + 1] == "abc":
                last_start = r - 2
            total += r - last_start  # starts from last_start + 1 to r avoid every "abc"
        return total
