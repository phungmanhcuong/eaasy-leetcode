class Solution:
    def getFinalState(self, nums: List[int], k: int, multiplier: int) -> List[int]:
        a = nums[:]
        heap = [(x, i) for i, x in enumerate(a)]  # the smallest first, the first one on ties
        heapq.heapify(heap)
        for _ in range(k):
            _, i = heapq.heappop(heap)
            a[i] *= multiplier
            heapq.heappush(heap, (a[i], i))
        return a
