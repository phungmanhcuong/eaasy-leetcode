class Solution:
    def minOperations(self, nums: List[int]) -> int:
        def build(prefix: int, length: int) -> int:  # mirror the first half
            s = str(prefix)
            return int(s + s[:length // 2][::-1])

        def nearest(x: int) -> int:
            """Distance from x to the closest positive palindrome with the same parity."""
            text = str(x)
            best = None
            for length in range(max(1, len(text) - 1), len(text) + 2):
                half = (length + 1) // 2
                low = 10 ** (half - 1)
                prefixes = [f * low for f in range(1, 10)] + [(f + 1) * low - 1 for f in range(1, 10)]  # first / last per digit
                if length == len(text):
                    h = int(text[:half])
                    prefixes += [h + d for d in range(-2, 3)]  # palindromes built from x's own first half
                for p in prefixes:
                    if low <= p < low * 10:
                        pal = build(p, length)
                        if pal >= 1 and pal % 2 == x % 2:
                            d = abs(pal - x)
                            best = d if best is None else min(best, d)
            return best

        return sum(nearest(x) // 2 for x in nums)  # each step moves by 2
