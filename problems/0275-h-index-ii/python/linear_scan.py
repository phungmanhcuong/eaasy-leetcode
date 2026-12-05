class Solution:
    def hIndex(self, citations: List[int]) -> int:
        n = len(citations)
        for i, c in enumerate(citations):
            if c >= n - i:
                return n - i  # the first index from which all remaining papers qualify
        return 0
