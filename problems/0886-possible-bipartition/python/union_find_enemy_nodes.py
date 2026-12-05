class Solution:
    def possibleBipartition(self, n: int, dislikes: List[List[int]]) -> bool:
        # node x stands for "x is in group A", node x + n for "x is in group B"
        parent = list(range(2 * n + 1))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for a, b in dislikes:
            if find(a) == find(b):
                return False  # already forced into the same group
            parent[find(a)] = find(b + n)  # a in A  <=>  b in B
            parent[find(b)] = find(a + n)  # b in A  <=>  a in B
        return True
