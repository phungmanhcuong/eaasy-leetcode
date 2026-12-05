class Solution:
    def maxChunksToSorted(self, arr: List[int]) -> int:
        chunks = total = expected = 0
        for i, x in enumerate(arr):
            total += x
            expected += i  # 0 + 1 + ... + i
            if total == expected:
                chunks += 1
        return chunks
