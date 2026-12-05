class Solution:
    def missingRolls(self, rolls: List[int], mean: int, n: int) -> List[int]:
        need = mean * (len(rolls) + n) - sum(rolls)  # what the missing rolls must add up to
        if not n <= need <= 6 * n:
            return []  # each roll is between 1 and 6
        base, extra = divmod(need, n)
        return [base + 1] * extra + [base] * (n - extra)  # as even as possible
