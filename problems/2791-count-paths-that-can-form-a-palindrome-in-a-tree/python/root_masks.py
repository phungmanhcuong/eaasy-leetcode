class Solution:
    def countPalindromePaths(self, parent: List[int], s: str) -> int:
        n = len(parent)
        children = defaultdict(list)
        for i in range(1, n):
            children[parent[i]].append(i)
        mask = [0] * n  # letter parities on the path from the root
        seen = Counter()
        pairs = 0
        stack = [0]
        while stack:
            v = stack.pop()
            m = mask[v]
            pairs += seen[m]  # same parities: every letter count is even
            pairs += sum(seen[m ^ (1 << b)] for b in range(26))  # exactly one odd letter
            seen[m] += 1
            for c in children[v]:
                mask[c] = m ^ (1 << (ord(s[c]) - 97))  # the edge to c carries letter s[c]
                stack.append(c)
        return pairs
