class Solution:
    def minInversions(self, words: List[str], target: List[int]) -> int:
        pos = [0] * len(words)
        for i, w in enumerate(target):
            pos[w] = i
        child, mark = [{}], [-1]  # trie: child[node][letter]; mark = word index or -1
        for i, w in enumerate(words):
            node = 0
            for c in w:
                if c not in child[node]:
                    child[node][c] = len(child)
                    child.append({})
                    mark.append(-1)
                node = child[node][c]
            mark[node] = i

        def greater_pairs(a, b) -> int:  # pairs (x in a, y in b) with x > y; both sorted
            count, j = 0, 0
            for x in a:
                while j < len(b) and b[j] < x:
                    j += 1
                count += j
            return count

        total = 0
        result = {}  # node -> sorted positions of the words in its subtree
        order, stack = [], [0]
        while stack:  # children are handled before their parents
            v = stack.pop()
            order.append(v)
            stack.extend(child[v].values())
        for v in reversed(order):
            kids = [result.pop(child[v][c]) for c in sorted(child[v])]
            k = len(kids)
            if k > 1:
                cost = [[greater_pairs(kids[a], kids[b]) if a != b else 0 for b in range(k)] for a in range(k)]
                add = [[0] * k for _ in range(1 << k)]  # add[mask][x] = cost of putting x after every subtree in mask
                for mask in range(1, 1 << k):
                    low = (mask & -mask).bit_length() - 1
                    prev = add[mask & (mask - 1)]
                    add[mask] = [prev[x] + cost[low][x] for x in range(k)]
                best = [inf] * (1 << k)
                best[0] = 0
                for mask in range(1 << k):
                    if best[mask] == inf:
                        continue
                    for x in range(k):
                        if not mask >> x & 1:
                            nxt = mask | 1 << x
                            best[nxt] = min(best[nxt], best[mask] + add[mask][x])
                total += best[-1]
            merged = sorted(p for kid in kids for p in kid)
            if mark[v] >= 0:
                p = pos[mark[v]]
                total += bisect_left(merged, p)  # this word comes first, before every word below it
                insort(merged, p)
            result[v] = merged
        return total
