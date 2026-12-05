class Solution:
    def maxSubstrings(self, word: str) -> int:
        first = {}  # first position of each letter since the last piece
        count = 0
        for i, c in enumerate(word):
            if c in first and i - first[c] + 1 >= 4:  # a piece from first[c] to i fits
                count += 1
                first = {}  # start over after this piece
            elif c not in first:
                first[c] = i
        return count
