class Solution:
    def largestComponentSize(self, nums: List[int]) -> int:
        parent = list(range(max(nums) + 1))  # nodes are the integers: numbers and primes share the id space

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for x in nums:
            rest, p = x, 2
            while p * p <= rest:
                if rest % p == 0:
                    parent[find(x)] = find(p)  # x hangs on each of its prime factors
                    while rest % p == 0:
                        rest //= p
                p += 1
            if rest > 1:
                parent[find(x)] = find(rest)  # the remaining prime factor
        return max(Counter(find(x) for x in nums).values())
