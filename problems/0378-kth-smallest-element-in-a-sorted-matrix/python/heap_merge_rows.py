class Solution:
    def kthSmallest(self, matrix: List[List[int]], k: int) -> int:
        n = len(matrix)
        heap = [(matrix[r][0], r, 0) for r in range(min(n, k))]  # every row starts with its smallest element
        heapify(heap)
        for _ in range(k - 1):  # remove the k - 1 smallest
            _, r, c = heap[0]
            if c + 1 < n:
                heapreplace(heap, (matrix[r][c + 1], r, c + 1))
            else:
                heappop(heap)
        return heap[0][0]
