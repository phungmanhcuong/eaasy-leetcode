class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: List[List[int]]) -> str:
        n = len(s)
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for a, b in pairs:
            parent[find(a)] = find(b)
        groups = defaultdict(list)  # root -> its positions, in increasing order
        for i in range(n):
            groups[find(i)].append(i)
        res = [""] * n
        for positions in groups.values():
            letters = sorted(s[i] for i in positions)
            for i, letter in zip(positions, letters):
                res[i] = letter  # the smallest letters go to the earliest positions
        return "".join(res)
