class Trie:
    END = "$"  # marker key: a word ends at this node

    def __init__(self):
        self.root = {}

    def insert(self, word: str) -> None:
        node = self.root
        for c in word:
            node = node.setdefault(c, {})
        node[self.END] = True

    def search(self, word: str) -> bool:
        node = self._walk(word)
        return node is not None and self.END in node

    def startsWith(self, prefix: str) -> bool:
        return self._walk(prefix) is not None

    def _walk(self, s: str):
        """The node reached by spelling s from the root, or None if the path does not exist."""
        node = self.root
        for c in s:
            node = node.get(c)
            if node is None:
                return None
        return node
