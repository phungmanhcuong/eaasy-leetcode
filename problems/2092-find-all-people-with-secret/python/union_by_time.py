class Solution:
    def findAllPeople(self, n: int, meetings: List[List[int]], firstPerson: int) -> List[int]:
        parent = list(range(n))
        parent[firstPerson] = 0  # person 0's group = people who know the secret

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        meetings = sorted(meetings, key=lambda m: m[2])
        for _, group in groupby(meetings, key=lambda m: m[2]):  # all meetings at one time
            group = list(group)
            for a, b, _ in group:
                ra, rb = find(a), find(b)
                if ra != rb:
                    if ra == find(0):
                        ra, rb = rb, ra  # keep person 0's group root fixed
                    parent[ra] = rb
            for a, b, _ in group:  # the secret did not reach these people at this time: undo
                for p in (a, b):
                    if find(p) != find(0):
                        parent[p] = p
        return [p for p in range(n) if find(p) == find(0)]
