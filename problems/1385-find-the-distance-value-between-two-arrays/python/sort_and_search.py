class Solution:
    def findTheDistanceValue(self, arr1: List[int], arr2: List[int], d: int) -> int:
        b = sorted(arr2)
        count = 0
        for x in arr1:
            i = bisect_left(b, x - d)  # first value >= x - d
            if i == len(b) or b[i] > x + d:
                count += 1  # nothing of arr2 lies in [x - d, x + d]
        return count
