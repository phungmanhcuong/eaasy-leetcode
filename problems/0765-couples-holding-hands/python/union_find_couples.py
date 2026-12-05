class Solution:
    def minSwapsCouples(self, row: List[int]) -> int:
        couples = len(row) // 2
        parent = list(range(couples))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        components = couples
        for i in range(0, len(row), 2):
            a, b = find(row[i] // 2), find(row[i + 1] // 2)  # the couples of the two people on this sofa
            if a != b:
                parent[a] = b
                components -= 1
        return couples - components  # a group of k entangled couples needs k - 1 swaps
