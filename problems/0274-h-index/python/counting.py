class Solution:
    def hIndex(self, citations: List[int]) -> int:
        n = len(citations)
        count = [0] * (n + 1)  # count[c]: papers with exactly c citations; count[n]: with n or more
        for c in citations:
            count[min(c, n)] += 1
        papers = 0  # papers with at least h citations
        for h in range(n, 0, -1):
            papers += count[h]
            if papers >= h:
                return h  # the largest h for which h papers have h or more citations
        return 0
