class Solution:
    def maxChunksToSorted(self, arr: List[int]) -> int:
        n = len(arr)
        min_right = [inf] * (n + 1)  # min_right[i]: smallest value in arr[i:]
        for i in range(n - 1, -1, -1):
            min_right[i] = min(arr[i], min_right[i + 1])
        chunks = 0
        max_left = -inf
        for i, x in enumerate(arr):
            max_left = max(max_left, x)
            if max_left <= min_right[i + 1]:
                chunks += 1  # nothing on the left has to move past this point
        return chunks
