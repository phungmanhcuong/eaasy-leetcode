class Solution:
    def countArrangement(self, n: int) -> int:
        # fits[pos]: the numbers (as a bit set) that may stand at position pos
        fits = [0] * (n + 2)
        for pos in range(1, n + 1):
            for x in range(1, n + 1):
                if x % pos == 0 or pos % x == 0:
                    fits[pos] |= 1 << (x - 1)
        ways = [0] * (1 << n)  # ways[mask]: arrangements of the numbers in mask on the first |mask| positions
        ways[0] = 1
        for mask in range(1 << n):
            w = ways[mask]
            if not w:
                continue
            free = fits[bin(mask).count("1") + 1] & ~mask  # numbers that fit the next position and are unused
            while free:
                bit = free & -free
                ways[mask | bit] += w
                free ^= bit
        return ways[-1]
