class Solution:
    def pickGifts(self, gifts: List[int], k: int) -> int:
        heap = [-g for g in gifts]  # a max-heap (stored negated)
        heapq.heapify(heap)
        for _ in range(k):
            heapq.heapreplace(heap, -isqrt(-heap[0]))  # the richest pile keeps only its square root
        return -sum(heap)
