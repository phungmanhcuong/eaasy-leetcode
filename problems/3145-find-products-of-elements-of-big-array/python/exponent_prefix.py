class Solution:
    def findProductsOfElements(self, queries: List[List[int]]) -> List[int]:
        def bit_count(m: int, weighted: bool) -> int:
            """Over the numbers 1..m: how many set bits, or the sum of their positions."""
            total = 0
            for b in range(51):
                cycle = 1 << (b + 1)
                ones = (m + 1) // cycle * (cycle // 2) + max(0, (m + 1) % cycle - cycle // 2)
                total += ones * b if weighted else ones
            return total

        def exponent_sum(n: int) -> int:
            """Sum of the exponents of the first n elements of big_nums."""
            lo, hi = 0, 1 << 50
            while lo < hi:  # the largest m whose numbers 1..m fit in n elements
                mid = (lo + hi + 1) // 2
                if bit_count(mid, False) <= n:
                    lo = mid
                else:
                    hi = mid - 1
            total = bit_count(lo, True)
            left = n - bit_count(lo, False)  # elements that come from the number lo + 1
            nxt, b = lo + 1, 0
            while left:
                if nxt >> b & 1:  # its lowest set bits come first
                    total += b
                    left -= 1
                b += 1
            return total

        return [pow(2, exponent_sum(to + 1) - exponent_sum(frm), mod) for frm, to, mod in queries]
