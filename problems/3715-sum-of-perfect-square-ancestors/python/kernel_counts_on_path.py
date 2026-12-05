class Solution:
    def sumOfAncestors(self, n: int, edges: List[List[int]], nums: List[int]) -> int:
        max_v = max(nums)
        spf = list(range(max_v + 1))  # smallest prime factor
        for i in range(2, int(max_v ** 0.5) + 1):
            if spf[i] == i:
                for j in range(i * i, max_v + 1, i):
                    if spf[j] == j:
                        spf[j] = i

        def kernel(x: int) -> int:
            """Square-free part: the product of primes with an odd power."""
            k = 1
            while x > 1:
                p, e = spf[x], 0
                while x % p == 0:
                    x //= p
                    e += 1
                if e % 2:
                    k *= p
            return k

        ker = [kernel(x) for x in nums]
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        on_path = Counter()  # square-free parts of the ancestors
        total = 0
        stack = [(0, -1, False)]
        while stack:
            v, parent, leaving = stack.pop()
            if leaving:
                on_path[ker[v]] -= 1  # v is no longer an ancestor
                continue
            total += on_path[ker[v]]  # ancestors with the same part
            on_path[ker[v]] += 1
            stack.append((v, parent, True))
            for u in adj[v]:
                if u != parent:
                    stack.append((u, v, False))
        return total
