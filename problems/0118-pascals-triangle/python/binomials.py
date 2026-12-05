class Solution:
    def generate(self, numRows: int) -> List[List[int]]:
        return [[comb(r, c) for c in range(r + 1)] for r in range(numRows)]
