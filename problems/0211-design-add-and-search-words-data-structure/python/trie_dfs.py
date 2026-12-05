class WordDictionary:
    END = "$"  # marker key: a word ends at this node

    def __init__(self):
        self.root = {}

    def addWord(self, word: str) -> None:
        node = self.root
        for c in word:
            node = node.setdefault(c, {})
        node[self.END] = True

    def search(self, word: str) -> bool:
        def match(pos: int, node: dict) -> bool:
            """Does word[pos:] match some word below `node`?"""
            if pos == len(word):
                return self.END in node
            c = word[pos]
            if c != ".":
                return c in node and match(pos + 1, node[c])
            # a dot: any existing child may continue the match
            return any(match(pos + 1, child) for key, child in node.items() if key != self.END)

        return match(0, self.root)
