class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        parent = {x: x for x in nums}
        size = {x: 1 for x in nums}

        def find(x: int) -> int:
            root = x
            while parent[root] != root:
                root = parent[root]
            while parent[x] != root:  # path compression
                parent[x], x = root, parent[x]
            return root

        best = 1 if nums else 0
        for x in parent:
            if x + 1 in parent:  # x and x + 1 belong to the same run
                a, b = find(x), find(x + 1)
                if a != b:
                    if size[a] < size[b]:
                        a, b = b, a  # attach the smaller group under the larger
                    parent[b] = a
                    size[a] += size[b]
                best = max(best, size[find(x)])
        return best
