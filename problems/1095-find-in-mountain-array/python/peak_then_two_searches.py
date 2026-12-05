class Solution:
    def findInMountainArray(self, target: int, mountainArr: "MountainArray") -> int:
        n = mountainArr.length()
        # 1. the peak: the first index whose right neighbour is smaller
        lo, hi = 0, n - 1
        while lo < hi:
            mid = (lo + hi) // 2
            if mountainArr.get(mid) < mountainArr.get(mid + 1):
                lo = mid + 1  # still climbing: the peak is to the right
            else:
                hi = mid
        peak = lo

        def search(lo: int, hi: int, ascending: bool) -> int:
            while lo <= hi:
                mid = (lo + hi) // 2
                value = mountainArr.get(mid)
                if value == target:
                    return mid
                if (value < target) == ascending:
                    lo = mid + 1  # the target lies further along the slope
                else:
                    hi = mid - 1
            return -1

        # 2. the ascending part first (it holds the smaller index), 3. then the descending part
        found = search(0, peak, True)
        return found if found >= 0 else search(peak + 1, n - 1, False)
