class Solution:
    def findSmallestSetOfVertices(self, n: int, edges: List[List[int]]) -> List[int]:
        has_incoming = {b for _, b in edges}
        return [v for v in range(n) if v not in has_incoming]  # nothing leads here: must be a start
