class WordFilter:
    def __init__(self, words: List[str]):
        self.best = {}  # (prefix, suffix) -> largest index
        for index, w in enumerate(words):
            for p in range(1, len(w) + 1):
                for s in range(len(w)):
                    self.best[w[:p], w[s:]] = index  # later words overwrite earlier ones

    def f(self, pref: str, suff: str) -> int:
        return self.best.get((pref, suff), -1)
