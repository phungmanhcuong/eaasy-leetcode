class MapSum:
    def __init__(self):
        self.root = {}  # node: {letter: child node, "#": sum of the values of all keys through this node}
        self.values = {}

    def insert(self, key: str, val: int) -> None:
        delta = val - self.values.get(key, 0)  # an overwrite changes the sums by the difference
        self.values[key] = val
        node = self.root
        for c in key:
            node = node.setdefault(c, {})
            node["#"] = node.get("#", 0) + delta

    def sum(self, prefix: str) -> int:
        node = self.root
        for c in prefix:
            if c not in node:
                return 0  # no key starts with this prefix
            node = node[c]
        return node["#"]
