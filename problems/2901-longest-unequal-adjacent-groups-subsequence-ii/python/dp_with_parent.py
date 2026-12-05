class Solution:
    def getWordsInLongestSubsequence(self, words: List[str], groups: List[int]) -> List[str]:
        n = len(words)

        def one_letter_apart(a: str, b: str) -> bool:
            return len(a) == len(b) and sum(x != y for x, y in zip(a, b)) == 1

        best = [1] * n  # longest valid list ending at word i
        prev = [-1] * n  # the word before i in that list
        for i in range(n):
            for j in range(i):
                if groups[j] != groups[i] and one_letter_apart(words[j], words[i]) and best[j] + 1 > best[i]:
                    best[i], prev[i] = best[j] + 1, j
        i = max(range(n), key=lambda t: best[t])
        res = []
        while i != -1:  # walk back along the remembered words
            res.append(words[i])
            i = prev[i]
        return res[::-1]
