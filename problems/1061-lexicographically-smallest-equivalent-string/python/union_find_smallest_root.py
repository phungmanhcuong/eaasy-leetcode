class Solution:
    def smallestEquivalentString(self, s1: str, s2: str, baseStr: str) -> str:
        parent = {c: c for c in "abcdefghijklmnopqrstuvwxyz"}

        def find(x: str) -> str:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for a, b in zip(s1, s2):
            a, b = find(a), find(b)
            if a < b:
                parent[b] = a  # the smaller letter stays the representative of the class
            else:
                parent[a] = b
        return "".join(find(c) for c in baseStr)
