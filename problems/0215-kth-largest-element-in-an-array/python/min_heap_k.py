class Solution:
    def findKthLargest(self, nums: List[int], k: int) -> int:
        heap = []  # min-heap holding the k largest values so far
        for x in nums:
            if len(heap) < k:
                heappush(heap, x)
            elif x > heap[0]:
                heapreplace(heap, x)  # drop the smallest of the k and put x in
        return heap[0]  # the smallest of the k largest = the k-th largest
