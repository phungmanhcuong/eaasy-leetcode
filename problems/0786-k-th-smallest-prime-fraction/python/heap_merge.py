class Solution:
    def kthSmallestPrimeFraction(self, arr: List[int], k: int) -> List[int]:
        n = len(arr)
        # (value, i, j) for the fraction arr[i] / arr[j]; the smallest fraction of each numerator first
        heap = [(arr[i] / arr[-1], i, n - 1) for i in range(n - 1)]
        heapify(heap)
        for _ in range(k - 1):
            _, i, j = heappop(heap)
            if j - 1 > i:
                heappush(heap, (arr[i] / arr[j - 1], i, j - 1))  # same numerator, next smaller denominator
        _, i, j = heap[0]
        return [arr[i], arr[j]]
