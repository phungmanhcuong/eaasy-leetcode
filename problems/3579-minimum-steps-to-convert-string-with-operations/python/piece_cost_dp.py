class Solution:
    def minOperations(self, word1: str, word2: str) -> int:
        n = len(word1)

        def fix(a: str, b: str) -> int:
            """Replacements and swaps to turn a into b."""
            wrong = Counter((x, y) for x, y in zip(a, b) if x != y)  # (have, want) pairs
            pairs = sum(min(c, wrong[(y, x)]) for (x, y), c in wrong.items() if x < y)  # one swap fixes both
            return sum(wrong.values()) - pairs

        best = [0] + [inf] * n  # best[j]: fewest operations for the first j letters
        for j in range(1, n + 1):
            for i in range(j):  # the last piece is i .. j-1
                piece, want = word1[i:j], word2[i:j]
                cost = min(fix(piece, want), 1 + fix(piece[::-1], want))  # as is, or reversed first
                best[j] = min(best[j], best[i] + cost)
        return best[n]
