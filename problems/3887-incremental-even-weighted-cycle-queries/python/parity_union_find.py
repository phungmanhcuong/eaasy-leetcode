class Solution:
    def numberOfEdgesAdded(self, n: int, edges: List[List[int]]) -> int:
        parent = list(range(n))
        parity = [0] * n  # label of a node XOR label of its parent

        def find(x: int) -> int:  # also makes parity[x] relative to the root
            path = []
            while parent[x] != x:
                path.append(x)
                x = parent[x]
            root = x
            for y in reversed(path):  # nodes nearest the root first
                if parent[y] != root:
                    parity[y] ^= parity[parent[y]]
                parent[y] = root
            return root

        added = 0
        for u, v, w in edges:
            ru, rv = find(u), find(v)
            if ru == rv:
                if parity[u] ^ parity[v] == w:
                    added += 1  # every new cycle stays even
            else:
                parent[ru] = rv
                parity[ru] = parity[u] ^ parity[v] ^ w  # choose the labels so this edge fits
                added += 1
        return added
