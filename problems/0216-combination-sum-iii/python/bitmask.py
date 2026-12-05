class Solution:
    def combinationSum3(self, k: int, n: int) -> List[List[int]]:
        # every way to choose k of the digits 1..9; keep those with the right sum
        return [list(c) for c in combinations(range(1, 10), k) if sum(c) == n]
