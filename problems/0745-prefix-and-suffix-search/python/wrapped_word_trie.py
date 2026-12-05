class WordFilter:
    def __init__(self, words: List[str]):
        self.root = {}  # node: {character: child, "#": largest word index passing through}
        for index, w in enumerate(words):
            for s in range(len(w) + 1):  # every suffix, including the empty one
                node = self.root
                for c in w[s:] + "{" + w:
                    node = node.setdefault(c, {})
                    node["#"] = index  # words arrive in increasing index order

    def f(self, pref: str, suff: str) -> int:
        node = self.root
        for c in suff + "{" + pref:
            if c not in node:
                return -1
            node = node[c]
        return node["#"]
