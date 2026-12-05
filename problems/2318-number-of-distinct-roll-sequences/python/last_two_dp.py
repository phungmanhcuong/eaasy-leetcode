class Solution:
    def distinctSequences(self, n: int) -> int:
        mod = 1_000_000_007
        if n == 1:
            return 6
        dp = {(a, b): 1 for a in range(1, 7) for b in range(1, 7) if a != b and gcd(a, b) == 1}  # last two rolls
        for _ in range(n - 2):
            nxt = defaultdict(int)
            for (a, b), ways in dp.items():
                for c in range(1, 7):
                    if c != b and c != a and gcd(b, c) == 1:  # neighbours coprime; equal rolls 3+ apart
                        nxt[(b, c)] = (nxt[(b, c)] + ways) % mod
            dp = nxt
        return sum(dp.values()) % mod
