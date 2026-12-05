class Solution:
    def minimumDeletions(self, word: str, k: int) -> int:
        freq = Counter(word).values()
        best = inf
        for low in freq:  # the smallest count we keep
            deletions = sum(f if f < low else max(0, f - (low + k)) for f in freq)  # too rare / too common
            best = min(best, deletions)
        return best
