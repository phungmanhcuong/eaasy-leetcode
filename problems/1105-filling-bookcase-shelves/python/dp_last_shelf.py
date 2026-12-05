class Solution:
    def minHeightShelves(self, books: List[List[int]], shelfWidth: int) -> int:
        n = len(books)
        best = [0] + [inf] * n  # best[i]: smallest total height for the first i books
        for i in range(1, n + 1):
            width = tallest = 0
            for j in range(i, 0, -1):  # the last shelf holds books j..i
                width += books[j - 1][0]
                if width > shelfWidth:
                    break
                tallest = max(tallest, books[j - 1][1])
                best[i] = min(best[i], best[j - 1] + tallest)
        return best[n]
