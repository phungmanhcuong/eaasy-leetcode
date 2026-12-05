class Solution:
    def removeAlmostEqualCharacters(self, word: str) -> int:
        changes, i = 0, 1
        while i < len(word):
            if abs(ord(word[i]) - ord(word[i - 1])) <= 1:
                changes += 1  # change word[i]; it now differs from both neighbours
                i += 2  # the pair (i, i + 1) is fixed too
            else:
                i += 1
        return changes
