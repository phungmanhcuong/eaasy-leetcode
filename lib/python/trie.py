class Trie:
    """Insert words and ask whether a word or a prefix is present, in O(word length)."""

    def __init__(self):
        self.children = [{}]  # node -> {letter: child}
        self.end = [False]

    def insert(self, word: str) -> None:
        node = 0
        for ch in word:
            if ch not in self.children[node]:
                self.children[node][ch] = len(self.children)
                self.children.append({})
                self.end.append(False)
            node = self.children[node][ch]
        self.end[node] = True

    def _walk(self, s: str):
        node = 0
        for ch in s:
            node = self.children[node].get(ch)
            if node is None:
                return None
        return node

    def contains(self, word: str) -> bool:
        node = self._walk(word)
        return node is not None and self.end[node]

    def has_prefix(self, prefix: str) -> bool:
        return self._walk(prefix) is not None
