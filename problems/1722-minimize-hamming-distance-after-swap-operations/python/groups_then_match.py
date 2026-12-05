class Solution:
    def minimumHammingDistance(self, source: List[int], target: List[int], allowedSwaps: List[List[int]]) -> int:
        n = len(source)
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for a, b in allowedSwaps:
            parent[find(a)] = find(b)  # swaps chain together: any order within a group
        have = defaultdict(Counter)  # group -> value -> count in source
        for i, v in enumerate(source):
            have[find(i)][v] += 1
        mismatches = 0
        for i, v in enumerate(target):
            counts = have[find(i)]
            if counts[v]:
                counts[v] -= 1  # a matching value can be moved here
            else:
                mismatches += 1
        return mismatches
