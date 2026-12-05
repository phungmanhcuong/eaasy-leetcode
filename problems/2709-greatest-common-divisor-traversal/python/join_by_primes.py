class Solution:
    def canTraverseAllPairs(self, nums: List[int]) -> bool:
        n = len(nums)
        if n == 1:
            return True
        parent = {}

        def find(x):
            parent.setdefault(x, x)
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for i, x in enumerate(nums):
            if x == 1:
                return False  # 1 shares no factor with anything
            p = 2
            while p * p <= x:
                if x % p == 0:
                    parent[find(i)] = find(("p", p))  # primes are extra nodes
                    while x % p == 0:
                        x //= p
                p += 1
            if x > 1:
                parent[find(i)] = find(("p", x))
        root = find(0)
        return all(find(i) == root for i in range(1, n))
