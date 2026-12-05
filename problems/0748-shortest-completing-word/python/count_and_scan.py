class Solution:
    def shortestCompletingWord(self, licensePlate: str, words: List[str]) -> str:
        need = Counter(c.lower() for c in licensePlate if c.isalpha())
        best = None
        for w in words:
            if best is not None and len(w) >= len(best):
                continue  # not shorter: an earlier word of the same length wins
            have = Counter(w)
            if all(have[c] >= k for c, k in need.items()):
                best = w
        return best
