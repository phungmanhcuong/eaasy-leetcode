class Solution:
    def countVowelStrings(self, n: int) -> int:
        return comb(n + 4, 4)  # split n letters into counts of a, e, i, o, u
