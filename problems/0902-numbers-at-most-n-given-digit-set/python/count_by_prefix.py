class Solution:
    def atMostNGivenDigitSet(self, digits: List[str], n: int) -> int:
        s = str(n)
        d = len(digits)
        # every number with fewer digits than n is smaller: d^l of each length l
        count = sum(d ** l for l in range(1, len(s)))
        # numbers with the same length as n: walk n's digits while the prefix stays equal to n's
        for i, target in enumerate(s):
            rest = d ** (len(s) - 1 - i)  # free choices for the remaining positions
            count += rest * sum(digit < target for digit in digits)  # smaller here: the rest is unrestricted
            if target not in digits:
                return count  # the prefix cannot stay equal to n's
        return count + 1  # n itself is writable
