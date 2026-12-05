class Solution:
    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        trie = {}
        for root in dictionary:
            node = trie
            for c in root:
                node = node.setdefault(c, {})
            node["$"] = True  # a dictionary root ends here

        def shorten(word: str) -> str:
            node = trie
            for i, c in enumerate(word):
                if c not in node:
                    return word  # no root continues this way
                node = node[c]
                if "$" in node:
                    return word[:i + 1]  # the first root met is the shortest
            return word

        return " ".join(shorten(w) for w in sentence.split(" "))
