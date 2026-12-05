class Solution:
    def isPossible(self, target: List[int]) -> bool:
        total = sum(target)
        heap = [-t for t in target]  # max-heap through negation
        heapq.heapify(heap)
        while -heap[0] > 1:
            largest = -heapq.heappop(heap)
            rest = total - largest  # the sum of everything else
            if rest == 1:
                return True  # [x, 1] can always be undone down to [1, 1]
            if rest == 0 or largest <= rest:
                return False  # the largest could not have been made from the rest
            previous = largest % rest  # undo several steps at once
            if previous == 0:
                return False
            heapq.heappush(heap, -previous)
            total = rest + previous
        return True
