class Solution:
    def suggestedProducts(self, products: List[str], searchWord: str) -> List[List[str]]:
        root = {}
        for p in sorted(products):  # inserting in sorted order keeps each node's list sorted
            node = root
            for c in p:
                node = node.setdefault(c, {"#": []})
                if len(node["#"]) < 3:
                    node["#"].append(p)  # the three smallest products below this node
        res = []
        node = root
        for c in searchWord:
            node = node.get(c) if node is not None else None
            res.append(node["#"] if node is not None else [])
        return res
