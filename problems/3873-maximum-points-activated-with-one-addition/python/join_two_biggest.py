class Solution:
    def maxActivated(self, points: List[List[int]]) -> int:
        parent = {}

        def find(x):
            parent.setdefault(x, x)
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for x, y in points:
            parent[find(("x", x))] = find(("y", y))  # same x or same y: same group
        size = Counter(find(("x", x)) for x, _ in points)  # group -> number of points
        top = sorted(size.values(), reverse=True)[:2] + [0]
        return top[0] + top[1] + 1  # the new point links the two largest groups
