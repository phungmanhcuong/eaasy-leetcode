class Solution:
    def kthSmallestPrimeFraction(self, arr: List[int], k: int) -> List[int]:
        n = len(arr)
        lo, hi = 0.0, 1.0
        while True:
            mid = (lo + hi) / 2
            count = 0  # fractions arr[i] / arr[j] that are <= mid
            p, q = 0, 1  # the largest such fraction is p / q
            i = -1
            for j in range(1, n):
                # as the denominator grows, more numerators qualify: i only moves right
                while i + 1 < j and arr[i + 1] <= mid * arr[j]:
                    i += 1
                count += i + 1
                if i >= 0 and arr[i] * q > p * arr[j]:  # compare exactly, without division
                    p, q = arr[i], arr[j]
            if count == k:
                return [p, q]  # exactly k fractions are <= mid: the largest of them is the k-th
            if count < k:
                lo = mid
            else:
                hi = mid
