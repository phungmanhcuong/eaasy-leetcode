class Solution:
    def numDupDigitsAtMostN(self, n: int) -> int:
        def permutations_count(m: int, k: int) -> int:
            """Ordered selections of k out of m items."""
            res = 1
            for i in range(k):
                res *= m - i
            return res

        digits = [int(c) for c in str(n + 1)]  # count numbers strictly below n + 1
        length = len(digits)
        # shorter numbers with all digits different: 9 choices for the first digit
        distinct = sum(9 * permutations_count(9, l - 1) for l in range(1, length))
        used = set()
        for i, d in enumerate(digits):
            for smaller in range(1 if i == 0 else 0, d):
                if smaller not in used:
                    # prefix equal to n's, a smaller digit here, the rest filled with unused digits
                    distinct += permutations_count(9 - i, length - i - 1)
            if d in used:
                break  # n's own prefix already repeats a digit
            used.add(d)
        return n - distinct
