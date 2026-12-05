class Solution:
    def totalCost(self, costs: List[int], k: int, candidates: int) -> int:
        heap = []  # (cost, index): cheapest, then smallest index
        left, right = 0, len(costs) - 1
        for _ in range(candidates):
            if left <= right:
                heap.append((costs[left], left))
                left += 1
        for _ in range(candidates):
            if left <= right:
                heap.append((costs[right], right))
                right -= 1
        heapq.heapify(heap)
        total = 0
        for _ in range(k):
            cost, i = heapq.heappop(heap)
            total += cost
            if left <= right:  # refill from the side the hired worker came from
                if i < left:
                    heapq.heappush(heap, (costs[left], left))
                    left += 1
                else:
                    heapq.heappush(heap, (costs[right], right))
                    right -= 1
        return total
