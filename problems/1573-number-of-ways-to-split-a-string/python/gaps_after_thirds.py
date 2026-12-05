class Solution:
    def numWays(self, s: str) -> int:
        mod = 1_000_000_007
        n = len(s)
        ones = [i for i, c in enumerate(s) if c == "1"]
        if not ones:
            return (n - 1) * (n - 2) // 2 % mod  # choose any 2 of the n - 1 gaps
        if len(ones) % 3:
            return 0
        t = len(ones) // 3
        first_cut = ones[t] - ones[t - 1]  # gaps between the last one of part 1 and the first of part 2
        second_cut = ones[2 * t] - ones[2 * t - 1]
        return first_cut * second_cut % mod
