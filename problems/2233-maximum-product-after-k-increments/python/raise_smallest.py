class Solution:
    def maximumProduct(self, nums: List[int], k: int) -> int:
        heap = nums[:]
        heapq.heapify(heap)
        for _ in range(k):
            heapq.heapreplace(heap, heap[0] + 1)  # +1 on the smallest number grows the product the most
        product = 1
        for x in heap:
            product = product * x % 1_000_000_007
        return product
