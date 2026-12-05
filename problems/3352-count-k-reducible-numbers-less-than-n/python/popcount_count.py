class Solution:
    def countKReducibleNumbers(self, s: str, k: int) -> int:
        mod = 1_000_000_007
        length = len(s)
        steps = [0] * (length + 1)  # steps[c]: operations to bring c down to 1
        for c in range(2, length + 1):
            steps[c] = 1 + steps[bin(c).count("1")]
        below = [0] * (length + 1)  # below[c]: numbers smaller than n with exactly c ones
        ones_so_far = 0
        for i, bit in enumerate(s):
            if bit == "1":
                rest = length - i - 1  # put a 0 here: the remaining bits are free
                for c in range(ones_so_far, ones_so_far + rest + 1):
                    below[c] = (below[c] + comb(rest, c - ones_so_far)) % mod
                ones_so_far += 1
        # one operation gets x to c, then steps[c] more
        return sum(below[c] for c in range(1, length + 1) if steps[c] + 1 <= k) % mod
