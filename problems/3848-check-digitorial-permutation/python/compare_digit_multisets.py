class Solution:
    def isDigitorialPermutation(self, n: int) -> bool:
        fact = [1] * 10
        for d in range(1, 10):
            fact[d] = fact[d - 1] * d
        total = sum(fact[int(c)] for c in str(n))  # the same for every reordering of n
        return sorted(str(total)) == sorted(str(n))  # total must itself be a reordering of n
