class Solution:
    def findTheString(self, lcp: List[List[int]]) -> str:
        n = len(lcp)
        word = [""] * n
        letters = iter("abcdefghijklmnopqrstuvwxyz")
        for i in range(n):
            if word[i]:
                continue
            c = next(letters, None)
            if c is None:
                return ""  # needs more than 26 letters
            for j in range(i, n):
                if not word[j] and lcp[i][j] > 0:
                    word[j] = c  # shares a first letter with position i
        real = [[0] * (n + 1) for _ in range(n + 1)]  # the lcp table of the word we built
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, -1, -1):
                real[i][j] = real[i + 1][j + 1] + 1 if word[i] == word[j] else 0
                if real[i][j] != lcp[i][j]:
                    return ""  # the given table is not possible
        return "".join(word)
