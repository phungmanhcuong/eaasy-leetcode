class Solution:
    def numberOfSubstrings(self, s: str) -> int:
        last = {"a": -1, "b": -1, "c": -1}  # last index of each letter seen so far
        count = 0
        for i, ch in enumerate(s):
            last[ch] = i
            # a substring ending at i contains all three iff it starts at or before the oldest of them
            count += min(last.values()) + 1
        return count
