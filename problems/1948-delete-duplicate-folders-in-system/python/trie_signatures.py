class Solution:
    def deleteDuplicateFolder(self, paths: List[List[str]]) -> List[List[str]]:
        trie = {}
        for p in paths:
            node = trie
            for name in p:
                node = node.setdefault(name, {})
        signature = {}  # id(folder) -> its signature
        seen = Counter()

        def sign(node: dict) -> str:
            """A folder's signature lists its children with their own signatures, in sorted order."""
            s = "".join(f"{name}({sign(kid)})" for name, kid in sorted(node.items()))
            signature[id(node)] = s
            if s:  # empty folders are never "identical" for this problem
                seen[s] += 1
            return s

        sign(trie)
        res = []

        def collect(node: dict, path: List[str]) -> None:
            for name, kid in node.items():
                s = signature[id(kid)]
                if s and seen[s] > 1:
                    continue  # a duplicate: it and everything inside it go
                res.append(path + [name])
                collect(kid, path + [name])

        collect(trie, [])
        return res
