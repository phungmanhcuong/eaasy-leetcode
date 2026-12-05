class Solution:
    def gcdSort(self, nums: List[int]) -> bool:
        top = max(nums)
        spf = list(range(top + 1))  # smallest prime factor of each number
        for i in range(2, isqrt(top) + 1):
            if spf[i] == i:
                for j in range(i * i, top + 1, i):
                    if spf[j] == j:
                        spf[j] = i
        parent = list(range(top + 1))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for x in nums:  # join x with each of its prime factors
            v = x
            while v > 1:
                parent[find(x)] = find(spf[v])
                v //= spf[v]
        # every value must be able to reach the place it ends up in after sorting
        return all(find(a) == find(b) for a, b in zip(nums, sorted(nums)))
