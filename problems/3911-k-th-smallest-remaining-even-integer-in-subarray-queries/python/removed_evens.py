class Solution:
    def kthRemainingInteger(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        even_before = [0]  # how many even numbers among nums[:i]
        evens = []
        for x in nums:
            even_before.append(even_before[-1] + (x % 2 == 0))
            if x % 2 == 0:
                evens.append(x)
        ans = []
        for l, r, k in queries:
            start, end = even_before[l], even_before[r + 1]  # removed evens are evens[start:end]
            lo, hi = start, end
            while lo < hi:  # first removed even with at least k survivors before it
                mid = (lo + hi) // 2
                if evens[mid] // 2 - (mid - start + 1) < k:
                    lo = mid + 1
                else:
                    hi = mid
            ans.append(2 * (k + lo - start))  # lo - start removed evens come before the answer
        return ans
