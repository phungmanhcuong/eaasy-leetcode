class Solution:
    def findKthNumber(self, m: int, n: int, k: int) -> int:
        heap = [(i, i, 1) for i in range(1, m + 1)]  # (value, row, column); row i is i, 2i, ..., ni
        for _ in range(k - 1):
            value, row, col = heap[0]
            if col < n:
                heapreplace(heap, (value + row, row, col + 1))  # the next entry of the same row
            else:
                heappop(heap)
        return heap[0][0]
