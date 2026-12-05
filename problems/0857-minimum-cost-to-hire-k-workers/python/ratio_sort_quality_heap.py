class Solution:
    def mincostToHireWorkers(self, quality: List[int], wage: List[int], k: int) -> float:
        workers = sorted((w / q, q) for q, w in zip(quality, wage))  # by wage / quality ascending
        heap = []  # qualities kept, as a max-heap (negated)
        total = 0  # total quality of the kept workers
        best = inf
        for ratio, q in workers:
            heappush(heap, -q)
            total += q
            if len(heap) > k:
                total += heappop(heap)  # drop the largest quality (the popped value is negative)
            if len(heap) == k:
                # this worker has the highest ratio in the group: everyone is paid at that rate
                best = min(best, total * ratio)
        return best
