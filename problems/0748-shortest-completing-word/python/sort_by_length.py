class Solution:
    def shortestCompletingWord(self, licensePlate: str, words: List[str]) -> str:
        need = Counter(c for c in licensePlate.lower() if c.isalpha())
        for w in sorted(words, key=len):  # stable: ties keep the input order
            if not need - Counter(w):  # nothing of the plate is left uncovered
                return w
        return ""
