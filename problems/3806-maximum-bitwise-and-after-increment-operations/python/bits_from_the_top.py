class Solution:
    def maximumAND(self, nums: List[int], k: int, m: int) -> int:
        def raise_cost(x: int, want: int) -> int:
            """Smallest increase that makes x contain every bit of want."""
            if x & want == want:
                return 0
            p = (want & ~x).bit_length() - 1  # the highest wanted bit x is missing
            y = ((x >> p) | 1) << p  # set that bit, clear everything below it
            y |= want & ((1 << p) - 1)  # then add the wanted lower bits
            return y - x

        ans = 0
        for bit in range(31, -1, -1):
            want = ans | (1 << bit)  # try to add this bit
            if sum(sorted(raise_cost(x, want) for x in nums)[:m]) <= k:  # the m cheapest numbers
                ans = want
        return ans
