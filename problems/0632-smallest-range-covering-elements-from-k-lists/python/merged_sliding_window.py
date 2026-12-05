class Solution:
    def smallestRange(self, nums: List[List[int]]) -> List[int]:
        k = len(nums)
        merged = sorted((v, i) for i, lst in enumerate(nums) for v in lst)  # (value, list index)
        in_window = [0] * k  # how many elements of each list the window holds
        covered = 0  # lists with at least one element in the window
        best = None
        left = 0
        for value, i in merged:
            in_window[i] += 1
            if in_window[i] == 1:
                covered += 1
            while covered == k:  # every list is represented: record, then shrink from the left
                low, j = merged[left]
                if best is None or value - low < best[1] - best[0]:
                    best = (low, value)
                in_window[j] -= 1
                if in_window[j] == 0:
                    covered -= 1
                left += 1
        return list(best)
