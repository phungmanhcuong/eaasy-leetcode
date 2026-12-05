class Trie:
    def __init__(self):
        self.root = [None] * 27  # 26 children; index 26 holds "a word ends here"

    def insert(self, word: str) -> None:
        node = self.root
        for c in word:
            i = ord(c) - ord("a")
            if node[i] is None:
                node[i] = [None] * 27
            node = node[i]
        node[26] = True

    def search(self, word: str) -> bool:
        node = self._walk(word)
        return node is not None and node[26] is True

    def startsWith(self, prefix: str) -> bool:
        return self._walk(prefix) is not None

    def _walk(self, s: str):
        """The node reached by spelling s from the root, or None if the path does not exist."""
        node = self.root
        for c in s:
            node = node[ord(c) - ord("a")]
            if node is None:
                return None
        return node
