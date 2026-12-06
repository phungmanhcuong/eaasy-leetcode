class UnionFind:
    """Groups that can be merged; find and union in almost O(1)."""

    def __init__(self, n: int):
        self.parent = list(range(n))
        self.size = [1] * n
        self.groups = n

    def find(self, x: int) -> int:
        while self.parent[x] != x:
            self.parent[x] = self.parent[self.parent[x]]  # path halving keeps trees flat
            x = self.parent[x]
        return x

    def union(self, a: int, b: int) -> bool:
        a, b = self.find(a), self.find(b)
        if a == b:
            return False  # already together
        if self.size[a] < self.size[b]:
            a, b = b, a  # hang the smaller tree under the bigger one
        self.parent[b] = a
        self.size[a] += self.size[b]
        self.groups -= 1
        return True
