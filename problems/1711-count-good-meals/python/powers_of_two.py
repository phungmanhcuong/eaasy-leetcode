class Solution:
    def countPairs(self, deliciousness: List[int]) -> int:
        seen = Counter()  # dishes met so far
        pairs = 0
        for d in deliciousness:
            pairs += sum(seen[(1 << b) - d] for b in range(22))  # two dishes add up to at most 2^21
            seen[d] += 1
        return pairs % 1_000_000_007
