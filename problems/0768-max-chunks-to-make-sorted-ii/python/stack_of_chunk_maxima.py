class Solution:
    def maxChunksToSorted(self, arr: List[int]) -> int:
        maxima = []  # the maximum of each chunk so far; non-decreasing towards the top
        for x in arr:
            if not maxima or x >= maxima[-1]:
                maxima.append(x)  # x can be a chunk of its own
            else:
                top = maxima.pop()  # x belongs before this chunk's maximum: merge
                while maxima and maxima[-1] > x:
                    maxima.pop()  # every chunk with a larger maximum is merged too
                maxima.append(top)  # the merged chunk keeps the largest maximum
        return len(maxima)
