class Solution:
    def appendCharacters(self, s: str, t: str) -> int:
        j = 0  # how much of t is already found in s, in order
        for c in s:
            if j < len(t) and c == t[j]:
                j += 1
        return len(t) - j  # the rest must be added at the end
