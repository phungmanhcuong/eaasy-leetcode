class Solution:
    def numSimilarGroups(self, strs: List[str]) -> int:
        n = len(strs)

        def similar(a: str, b: str) -> bool:
            return sum(x != y for x, y in zip(a, b)) <= 2

        seen = [False] * n
        groups = 0
        for start in range(n):
            if seen[start]:
                continue
            groups += 1
            seen[start] = True
            stack = [start]
            while stack:
                i = stack.pop()
                for j in range(n):  # the neighbours are found by testing every other string
                    if not seen[j] and similar(strs[i], strs[j]):
                        seen[j] = True
                        stack.append(j)
        return groups
