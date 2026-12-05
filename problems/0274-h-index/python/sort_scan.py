class Solution:
    def hIndex(self, citations: List[int]) -> int:
        h = 0
        # in descending order the paper of rank h + 1 must have at least h + 1 citations
        for c in sorted(citations, reverse=True):
            if c >= h + 1:
                h += 1
            else:
                break
        return h
