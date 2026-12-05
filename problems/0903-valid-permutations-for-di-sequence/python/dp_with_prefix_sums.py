class Solution:
    def numPermsDISequence(self, s: str) -> int:
        mod = 1_000_000_007
        # ways[j]: arrangements of the first i + 1 numbers that obey s[:i] and whose last element
        # is the (j + 1)-th smallest of the numbers used
        ways = [1]
        for i, c in enumerate(s, 1):
            nxt = [0] * (i + 1)
            if c == "I":
                total = 0  # previous ranks strictly below the new rank
                for j in range(i + 1):
                    nxt[j] = total
                    if j < i:
                        total = (total + ways[j]) % mod
            else:
                total = 0  # previous ranks at or above the new rank (they shift up by one)
                for j in range(i - 1, -1, -1):
                    total = (total + ways[j]) % mod
                    nxt[j] = total
            ways = nxt
        return sum(ways) % mod
