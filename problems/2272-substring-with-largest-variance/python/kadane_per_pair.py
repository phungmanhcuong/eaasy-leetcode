class Solution:
    def largestVariance(self, s: str) -> int:
        letters = set(s)
        best = 0
        for a in letters:  # a counts +1 (should be the most common)
            for b in letters:  # b counts -1 (should be the least common)
                if a == b:
                    continue
                any_sum, with_b = 0, -inf  # best sums ending here: any substring / one with at least one b
                for c in s:
                    if c == a:
                        any_sum = max(any_sum, 0) + 1
                        with_b += 1
                    elif c == b:
                        any_sum = max(any_sum, 0) - 1  # this b is in it, so both values match now
                        with_b = any_sum
                    best = max(best, with_b)
        return best
