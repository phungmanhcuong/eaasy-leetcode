class Solution:
    def findAllConcatenatedWordsInADict(self, words: List[str]) -> List[str]:
        shorter = set()  # every word handled so far
        res = []
        for w in sorted(words, key=len):  # shorter words first
            if shorter and w:
                n = len(w)
                ok = [True] + [False] * n  # ok[i]: the prefix of length i can be split into known words
                for i in range(1, n + 1):
                    for j in range(i):
                        if ok[j] and w[j:i] in shorter:
                            ok[i] = True
                            break
                if ok[n]:
                    res.append(w)
            shorter.add(w)  # a concatenated word may itself be a building block of a longer one
        return res
