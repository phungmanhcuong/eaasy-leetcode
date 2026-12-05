class Solution:
    def countVisiblePeople(self, n: int, pos: int, k: int) -> int:
        return comb(n - 1, k) * 2 % (10**9 + 7)  # which k of the others are visible; pos faces either way
