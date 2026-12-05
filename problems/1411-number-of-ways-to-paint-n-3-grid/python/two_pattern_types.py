class Solution:
    def numOfWays(self, n: int) -> int:
        mod = 1_000_000_007
        aba = abc = 6  # rows like red-green-red; rows with three different colours
        for _ in range(n - 1):
            aba, abc = (3 * aba + 2 * abc) % mod, (2 * aba + 2 * abc) % mod  # how many rows of each type fit below
        return (aba + abc) % mod
