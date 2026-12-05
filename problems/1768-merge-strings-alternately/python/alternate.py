class Solution:
    def mergeAlternately(self, word1: str, word2: str) -> str:
        out = []
        for i in range(max(len(word1), len(word2))):
            out.append(word1[i : i + 1])  # an empty string once the word has run out
            out.append(word2[i : i + 1])
        return "".join(out)
