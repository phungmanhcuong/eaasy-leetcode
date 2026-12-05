class Solution:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        words = set(dictionary)
        n = len(s)
        best = [0] * (n + 1)  # best[i]: fewest extra letters in s[:i]
        for i in range(1, n + 1):
            best[i] = best[i - 1] + 1  # letter i - 1 is left over
            for j in range(i):
                if s[j:i] in words:
                    best[i] = min(best[i], best[j])  # the prefix ends with a whole word
        return best[n]
