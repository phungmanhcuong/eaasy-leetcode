class Solution:
    def minOperations(self, s: str, k: int) -> int:
        n = len(s)
        zeros = s.count("0")
        if zeros == 0:
            return 0
        ones = n - zeros
        for t in range(1, 2 * n + 3):
            flips = t * k
            if flips < zeros or (flips - zeros) % 2:
                continue  # not enough flips, or the parity is wrong
            zero_max = t if t % 2 else t - 1  # a 0 needs an odd count, at most t
            one_max = t if t % 2 == 0 else t - 1  # a 1 needs an even count, at most t
            if zeros * zero_max + ones * one_max >= flips:
                return t
        return -1
