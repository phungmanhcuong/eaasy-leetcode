class WordDictionary:
    def __init__(self):
        self.by_length = defaultdict(set)

    def addWord(self, word: str) -> None:
        self.by_length[len(word)].add(word)

    def search(self, word: str) -> bool:
        candidates = self.by_length.get(len(word))
        if not candidates:
            return False
        if "." not in word:
            return word in candidates  # no wildcard: a plain lookup
        return any(all(p in (".", c) for p, c in zip(word, cand)) for cand in candidates)
