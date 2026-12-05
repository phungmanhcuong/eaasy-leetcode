class Solution:
    def maxScore(self, nums1: List[int], nums2: List[int], k: int) -> int:
        heap, total, best = [], 0, 0  # heap: the k largest nums1 so far
        for b, a in sorted(zip(nums2, nums1), reverse=True):  # largest nums2 first
            heapq.heappush(heap, a)
            total += a
            if len(heap) > k:
                total -= heapq.heappop(heap)  # drop the smallest nums1
            if len(heap) == k:
                best = max(best, total * b)  # b is the smallest nums2 so far
        return best
