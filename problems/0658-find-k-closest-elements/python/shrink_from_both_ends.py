class Solution:
    def findClosestElements(self, arr: List[int], k: int, x: int) -> List[int]:
        lo, hi = 0, len(arr) - 1
        while hi - lo + 1 > k:
            if x - arr[lo] > arr[hi] - x:
                lo += 1  # the left end is strictly farther
            else:
                hi -= 1  # the right end is farther, or a tie (the larger value goes)
        return arr[lo:hi + 1]
