class Solution:
    def shortestSuperstring(self, words: List[str]) -> str:
        n = len(words)
        # overlap[i][j]: longest suffix of words[i] that is a prefix of words[j]
        overlap = [[0] * n for _ in range(n)]
        for i, a in enumerate(words):
            for j, b in enumerate(words):
                if i != j:
                    overlap[i][j] = next((k for k in range(min(len(a), len(b)), 0, -1) if a.endswith(b[:k])), 0)
        # best[mask][last]: largest total overlap of an ordering of the words in mask that ends with `last`
        best = [[0] * n for _ in range(1 << n)]
        parent = [[-1] * n for _ in range(1 << n)]
        for mask in range(1, 1 << n):
            for last in range(n):
                if not mask >> last & 1:
                    continue
                prev_mask = mask ^ (1 << last)
                for p in range(n):
                    if prev_mask >> p & 1:
                        value = best[prev_mask][p] + overlap[p][last]
                        if parent[mask][last] == -1 or value > best[mask][last]:
                            best[mask][last] = value
                            parent[mask][last] = p
        full = (1 << n) - 1
        last = max(range(n), key=lambda i: best[full][i])
        # walk the parent pointers back to recover the order
        order = []
        mask = full
        while last != -1:
            order.append(last)
            mask, last = mask ^ (1 << last), parent[mask][last]
        order.reverse()
        result = words[order[0]]
        for prev, cur in zip(order, order[1:]):
            result += words[cur][overlap[prev][cur] :]  # skip the shared part
        return result
