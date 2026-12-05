class Solution:
    def minReverseOperations(self, n: int, p: int, banned: List[int], k: int) -> List[int]:
        nxt = list(range(n + 2))  # nxt[i]: a candidate for the first unvisited position >= i with i's parity

        def find(x: int) -> int:
            root = x
            while root < n + 2 and nxt[root] != root:
                root = nxt[root]
            while x < n + 2 and nxt[x] != x:  # shorten the path for later searches
                nxt[x], x = root, nxt[x]
            return root

        res = [-1] * n
        for b in banned:
            nxt[b] = b + 2  # never reachable
        nxt[p] = p + 2
        res[p] = 0
        queue = deque([p])
        while queue:
            i = queue.popleft()
            lo, hi = max(0, i - k + 1), min(i, n - k)  # window starts that contain i
            j, to = find(2 * lo + k - 1 - i), 2 * hi + k - 1 - i  # where i can land, in steps of 2
            while j <= to:
                res[j] = res[i] + 1
                nxt[j] = j + 2  # visited: skip it from now on
                queue.append(j)
                j = find(j + 2)
        return res
