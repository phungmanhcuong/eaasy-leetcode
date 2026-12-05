class Solution:
    def maxChunksToSorted(self, arr: List[int]) -> int:
        chunks = 0
        highest = 0
        for i, x in enumerate(arr):
            highest = max(highest, x)
            if highest == i:
                chunks += 1  # the first i + 1 values are exactly 0..i
        return chunks
