class Solution:
    def popcountDepth(self, n: int, k: int) -> int:
        if k == 0:
            return 1  # only the number 1

        def depth(x: int) -> int:
            d = 0
            while x != 1:
                x = bin(x).count("1")
                d += 1
            return d

        def count_with_bits(c: int) -> int:
            """Numbers from 1 to n with exactly c set bits."""
            count, used = 0, 0
            for b in range(n.bit_length() - 1, -1, -1):
                if n >> b & 1:
                    if 0 <= c - used <= b:
                        count += comb(b, c - used)  # put 0 here, then any c - used bits below
                    used += 1
            return count + (bin(n).count("1") == c)  # n itself

        total = sum(count_with_bits(c) for c in range(1, 65) if depth(c) == k - 1)
        return total - 1 if k == 1 else total  # 1 has one set bit but depth 0
