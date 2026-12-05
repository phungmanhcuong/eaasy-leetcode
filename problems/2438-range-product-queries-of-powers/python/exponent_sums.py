class Solution:
    def productQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        exps = [b for b in range(31) if n >> b & 1]  # the 1-bits of n, smallest first
        return [pow(2, sum(exps[l : r + 1]), 1_000_000_007) for l, r in queries]  # 2^a * 2^b = 2^(a + b)
