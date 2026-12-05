class Solution:
    def sortSentence(self, s: str) -> str:
        words = s.split()
        res = [""] * len(words)
        for w in words:
            res[int(w[-1]) - 1] = w[:-1]  # the last character is the position (from 1)
        return " ".join(res)
