class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        count = Counter(nums)
        heap = []  # min-heap of (frequency, value) holding the k best so far
        for value, f in count.items():
            if len(heap) < k:
                heappush(heap, (f, value))
            elif f > heap[0][0]:
                heapreplace(heap, (f, value))  # better than the weakest of the k
        return [value for _, value in heap]
