class Solution:
    def minFlipsMonoIncr(self, s: str) -> int:
        ones = flips = 0  # ones seen so far; fewest flips that make the prefix monotone
        for c in s:
            if c == "1":
                ones += 1  # a 1 at the end never breaks a monotone prefix
            else:
                # a 0 at the end: flip it to 1, or keep it and turn every earlier 1 into 0
                flips = min(flips + 1, ones)
        return flips
