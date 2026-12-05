class Solution:
    def triangleNumber(self, nums: List[int]) -> int:
        a = sorted(nums)
        n = len(a)
        count = 0
        for i in range(n - 2):
            if a[i] == 0:
                continue  # a side of length 0 cannot be part of a triangle
            for j in range(i + 1, n - 1):
                # third sides at indices j + 1 .. end that are shorter than a[i] + a[j]
                count += bisect_left(a, a[i] + a[j], j + 1) - (j + 1)
        return count
