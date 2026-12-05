class Solution:
    def findClosestElements(self, arr: List[int], k: int, x: int) -> List[int]:
        lo, hi = 0, len(arr) - k  # candidate left ends of the window
        while lo < hi:
            mid = (lo + hi) // 2
            # compare the element that would leave (arr[mid]) with the one that would enter (arr[mid + k])
            if x - arr[mid] > arr[mid + k] - x:
                lo = mid + 1  # the entering element is strictly closer: the window must move right
            else:
                hi = mid  # a tie keeps the smaller element
        return arr[lo:lo + k]
