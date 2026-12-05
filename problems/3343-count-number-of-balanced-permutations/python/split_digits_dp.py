class Solution:
    def countBalancedPermutations(self, num: str) -> int:
        mod = 1_000_000_007
        n = len(num)
        count = Counter(int(c) for c in num)
        total = sum(int(c) for c in num)
        if total % 2:
            return 0  # the two halves can never have equal sums
        half, evens = total // 2, (n + 1) // 2  # evens: positions 0, 2, 4, ...
        fact = [1] * (n + 1)
        for i in range(1, n + 1):
            fact[i] = fact[i - 1] * i % mod
        inv = [pow(f, mod - 2, mod) for f in fact]
        ways = [[0] * (half + 1) for _ in range(evens + 1)]  # e even positions used, their digit sum s
        ways[0][0] = 1
        for d in range(10):
            c = count[d]
            nxt = [[0] * (half + 1) for _ in range(evens + 1)]
            for e in range(evens + 1):
                for s in range(half + 1):
                    if ways[e][s]:
                        for k in range(min(c, evens - e) + 1):  # k copies of d go to even spots
                            if s + k * d > half:
                                break
                            nxt[e + k][s + k * d] = (nxt[e + k][s + k * d] + ways[e][s] * inv[k] * inv[c - k]) % mod
            ways = nxt
        return ways[evens][half] * fact[evens] * fact[n - evens] % mod
