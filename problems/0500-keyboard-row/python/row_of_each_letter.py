class Solution:
    def findWords(self, words: List[str]) -> List[str]:
        row = {c: r for r, letters in enumerate(("qwertyuiop", "asdfghjkl", "zxcvbnm")) for c in letters}
        res = []
        for w in words:
            lower = w.lower()
            if all(row[c] == row[lower[0]] for c in lower):
                res.append(w)
        return res
