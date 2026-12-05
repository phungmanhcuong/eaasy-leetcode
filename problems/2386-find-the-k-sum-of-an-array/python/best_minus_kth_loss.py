class Solution:
    def kSum(self, nums: List[int], k: int) -> int:
        best = sum(x for x in nums if x > 0)
        cost = sorted(abs(x) for x in nums)  # what it costs to change the best choice at this number
        # k-th smallest subset sum of `cost` (the empty set, 0, is the first)
        heap = [(cost[0], 0)]  # (subset sum, index of its largest chosen cost)
        loss = 0
        for _ in range(k - 1):
            loss, i = heapq.heappop(heap)
            if i + 1 < len(cost):
                heapq.heappush(heap, (loss + cost[i + 1], i + 1))  # also take the next cost
                heapq.heappush(heap, (loss - cost[i] + cost[i + 1], i + 1))  # swap the last cost for the next
        return best - loss
