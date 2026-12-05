class Solution:
    def minimumDeviation(self, nums: List[int]) -> int:
        heap = [-(x * 2 if x % 2 else x) for x in nums]  # each number at its largest possible value
        heapq.heapify(heap)  # negative values: the largest is on top
        low = -max(heap)
        best = inf
        while True:
            high = -heapq.heappop(heap)
            best = min(best, high - low)
            if high % 2:
                return best  # the largest number cannot shrink any more
            heapq.heappush(heap, -(high // 2))  # only shrinking the maximum can help
            low = min(low, high // 2)
