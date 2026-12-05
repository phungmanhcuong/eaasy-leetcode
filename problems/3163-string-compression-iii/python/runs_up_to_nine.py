class Solution:
    def compressedString(self, word: str) -> str:
        out = []
        i = 0
        while i < len(word):
            j = i
            while j < len(word) and word[j] == word[i] and j - i < 9:
                j += 1  # a run of at most 9
            out.append(f"{j - i}{word[i]}")
            i = j
        return "".join(out)
