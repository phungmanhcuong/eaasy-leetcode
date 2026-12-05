class Solution:
    def countGoodSubseq(self, nums: List[int], p: int, queries: List[List[int]]) -> int:
        n = len(nums)
        size = 1
        while size < n:
            size *= 2
        tree = [0] * (2 * size)  # gcd of the multiples of p (others count as 0)
        for i, x in enumerate(nums):
            if x % p == 0:
                tree[size + i] = x
        for i in range(size - 1, 0, -1):
            tree[i] = gcd(tree[2 * i], tree[2 * i + 1])
        multiples = sum(1 for x in nums if x % p == 0)
        answer = 0
        for i, v in queries:
            multiples += (v % p == 0) - (nums[i] % p == 0)
            nums[i] = v
            j = size + i
            tree[j] = v if v % p == 0 else 0
            j //= 2
            while j:
                tree[j] = gcd(tree[2 * j], tree[2 * j + 1])
                j //= 2
            if multiples == 0 or tree[1] != p:
                continue  # every usable subset has a gcd that is a larger multiple of p
            if multiples < n or n >= 8:
                answer += 1
            elif any(reduce(gcd, nums[:k] + nums[k + 1:]) == p for k in range(n)):  # can n - 1 numbers still reach p?
                answer += 1
        return answer
