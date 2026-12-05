class Solution:
    def numPermsDISequence(self, s: str) -> int:
        mod = 1_000_000_007
        ways = [1]
        for i, c in enumerate(s, 1):
            if c == "I":
                # the previous last element was smaller: its rank was below j
                ways = [sum(ways[:j]) % mod for j in range(i + 1)]
            else:
                # the previous last element was larger: after inserting the new one its old rank was >= j
                ways = [sum(ways[j:]) % mod for j in range(i + 1)]
        return sum(ways) % mod
