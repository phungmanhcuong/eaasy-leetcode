class Solution:
    def goodTriplets(self, nums1: List[int], nums2: List[int]) -> int:
        n = len(nums1)
        pos2 = [0] * n
        for i, v in enumerate(nums2):
            pos2[v] = i
        tree = [0] * (n + 1)  # Fenwick tree over positions in nums2
        total = 0
        for i, v in enumerate(nums1):
            p = pos2[v]  # where this value sits in nums2
            before, j = 0, p  # values earlier in nums1 that are also earlier in nums2
            while j > 0:
                before += tree[j]
                j -= j & -j
            after = (n - 1 - p) - (i - before)  # later in nums1 and later in nums2
            total += before * after  # this value as the middle of the triplet
            j = p + 1
            while j <= n:
                tree[j] += 1
                j += j & -j
        return total
