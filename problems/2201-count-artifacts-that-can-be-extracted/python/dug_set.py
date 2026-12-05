class Solution:
    def digArtifacts(self, n: int, artifacts: List[List[int]], dig: List[List[int]]) -> int:
        dug = set(map(tuple, dig))
        return sum(all((r, c) in dug for r in range(r1, r2 + 1) for c in range(c1, c2 + 1))  # every cell dug
                   for r1, c1, r2, c2 in artifacts)
