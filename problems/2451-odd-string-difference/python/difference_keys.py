class Solution:
    def oddString(self, words: List[str]) -> str:
        def key(w: str) -> tuple:
            return tuple(ord(b) - ord(a) for a, b in zip(w, w[1:]))

        counts = Counter(map(key, words))
        return next(w for w in words if counts[key(w)] == 1)  # the only word with its own pattern
