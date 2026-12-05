class Solution:
    def minJumps(self, nums: List[int]) -> int:
        n = len(nums)
        max_v = max(nums)
        spf = list(range(max_v + 1))  # smallest prime factor
        for i in range(2, int(max_v ** 0.5) + 1):
            if spf[i] == i:
                for j in range(i * i, max_v + 1, i):
                    if spf[j] == j:
                        spf[j] = i
        by_factor = defaultdict(list)  # prime -> indexes it divides
        for i, x in enumerate(nums):
            while x > 1:
                p = spf[x]
                by_factor[p].append(i)
                while x % p == 0:
                    x //= p
        dist = [-1] * n
        dist[0] = 0
        used = set()  # primes whose teleport was already used
        queue = deque([0])
        while queue:
            i = queue.popleft()
            if i == n - 1:
                return dist[i]
            nxt = [i - 1, i + 1]
            v = nums[i]
            if v > 1 and spf[v] == v and v not in used:  # a prime, used for the first time
                used.add(v)
                nxt += by_factor[v]
            for j in nxt:
                if 0 <= j < n and dist[j] == -1:
                    dist[j] = dist[i] + 1
                    queue.append(j)
        return -1
