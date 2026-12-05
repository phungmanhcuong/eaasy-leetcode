class Solution:
    def mergeArrays(self, nums1: List[List[int]], nums2: List[List[int]]) -> List[List[int]]:
        total = Counter()
        for key, value in nums1 + nums2:
            total[key] += value  # the same id in both lists adds up
        return [[key, total[key]] for key in sorted(total)]
