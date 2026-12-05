class Solution:
    def maxAverageRatio(self, classes: List[List[int]], extraStudents: int) -> float:
        def gain(p: int, t: int) -> float:
            """How much the ratio rises if one more passing student joins."""
            return (p + 1) / (t + 1) - p / t

        heap = [(-gain(p, t), p, t) for p, t in classes]  # negative gain: the biggest gain is on top
        heapq.heapify(heap)
        for _ in range(extraStudents):
            _, p, t = heapq.heappop(heap)
            heapq.heappush(heap, (-gain(p + 1, t + 1), p + 1, t + 1))
        return sum(p / t for _, p, t in heap) / len(classes)
