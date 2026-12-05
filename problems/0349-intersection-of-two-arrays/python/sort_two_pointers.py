class Solution:
    def intersection(self, nums1: List[int], nums2: List[int]) -> List[int]:
        a, b = sorted(nums1), sorted(nums2)
        res = []
        i = j = 0
        while i < len(a) and j < len(b):
            if a[i] < b[j]:
                i += 1
            elif a[i] > b[j]:
                j += 1
            else:
                if not res or res[-1] != a[i]:
                    res.append(a[i])  # a common value, recorded once
                i += 1
                j += 1
        return res
