class Solution:
    def rearrangeBarcodes(self, barcodes: List[int]) -> List[int]:
        heap = [(-count, value) for value, count in Counter(barcodes).items()]  # most frequent on top
        heapq.heapify(heap)
        res = []
        waiting = None  # the code placed last: it may not be used for the next position
        while heap:
            negative_count, value = heapq.heappop(heap)
            res.append(value)
            if waiting and waiting[0] < 0:
                heapq.heappush(heap, waiting)  # allowed again from the next position on
            waiting = (negative_count + 1, value)
        return res
