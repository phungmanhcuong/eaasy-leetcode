class Solution:
    def minDifference(self, nums: List[int]) -> int:
        n = len(nums)
        base = 0  # differences between known neighbours cannot change
        edge = []  # known numbers next to a gap
        for i, x in enumerate(nums):
            if x == -1:
                continue
            if i + 1 < n and nums[i + 1] != -1:
                base = max(base, abs(x - nums[i + 1]))
            if (i > 0 and nums[i - 1] == -1) or (i + 1 < n and nums[i + 1] == -1):
                edge.append(x)
        if not edge:
            return base  # no gap next to a known number
        lo, hi = min(edge), max(edge)

        def near(v: int, a, d: int) -> bool:
            return a is None or abs(v - a) <= d  # no neighbour: nothing to check

        def works(d: int) -> bool:
            x, y = lo + d, hi - d
            i = 0
            while i < n:
                if nums[i] != -1:
                    i += 1
                    continue
                j = i
                while j < n and nums[j] == -1:
                    j += 1
                a = nums[i - 1] if i > 0 else None
                b = nums[j] if j < n else None
                ok = any(near(v, a, d) and near(v, b, d) for v in (x, y))  # one value for the whole gap
                if not ok and j - i >= 2 and y - x <= d:  # start with one value, switch to the other
                    ok = (near(x, a, d) and near(y, b, d)) or (near(y, a, d) and near(x, b, d))
                if not ok:
                    return False
                i = j
            return True

        left, right = base, hi - lo
        while left < right:
            mid = (left + right) // 2
            if works(mid):
                right = mid
            else:
                left = mid + 1
        return left
