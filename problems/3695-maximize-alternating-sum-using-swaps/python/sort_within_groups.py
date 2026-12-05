class Solution:
    def maxAlternatingSum(self, nums: List[int], swaps: List[List[int]]) -> int:
        n = len(nums)
        parent = list(range(n))

        def find(v: int) -> int:
            while parent[v] != v:
                parent[v] = parent[parent[v]]
                v = parent[v]
            return v

        for a, b in swaps:
            parent[find(a)] = find(b)
        groups = defaultdict(list)  # root -> positions
        for i in range(n):
            groups[find(i)].append(i)
        total = 0
        for pos in groups.values():
            evens = sum(1 for i in pos if i % 2 == 0)
            vals = sorted((nums[i] for i in pos), reverse=True)
            total += sum(vals[:evens]) - sum(vals[evens:])  # largest values on the added spots
        return total
