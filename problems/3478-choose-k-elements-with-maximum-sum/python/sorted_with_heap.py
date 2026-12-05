class Solution:
    def findMaxSum(self, nums1: List[int], nums2: List[int], k: int) -> List[int]:
        n = len(nums1)
        order = sorted(range(n), key=lambda i: nums1[i])
        heap, total = [], 0  # the k largest nums2 values so far, and their sum
        res = [0] * n
        i = 0
        while i < n:
            j = i
            while j < n and nums1[order[j]] == nums1[order[i]]:
                res[order[j]] = total  # only strictly smaller nums1 values are in the heap
                j += 1
            for t in range(i, j):  # now add this group
                heapq.heappush(heap, nums2[order[t]])
                total += nums2[order[t]]
                if len(heap) > k:
                    total -= heapq.heappop(heap)  # drop the smallest
            i = j
        return res
