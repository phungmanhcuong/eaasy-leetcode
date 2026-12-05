class Solution:
    def createGrid(self, m: int, n: int) -> List[str]:
        # free: the top row and the right column
        return ["".join("." if i == 0 or j == n - 1 else "#" for j in range(n)) for i in range(m)]
