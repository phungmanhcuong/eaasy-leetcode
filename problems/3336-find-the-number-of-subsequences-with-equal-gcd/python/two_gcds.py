class Solution:
    def subsequencePairCount(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        ways = Counter({(0, 0): 1})  # (gcd of first, gcd of second) -> count; 0 = still empty
        for x in nums:
            nxt = Counter()
            for (a, b), w in ways.items():
                nxt[(a, b)] += w  # x goes nowhere
                nxt[(gcd(a, x), b)] += w  # x joins the first sequence
                nxt[(a, gcd(b, x))] += w  # x joins the second sequence
            ways = Counter({key: w % mod for key, w in nxt.items()})
        return sum(w for (a, b), w in ways.items() if a == b and a > 0) % mod  # same non-zero gcd
