class Solution:
    def advantageCount(self, nums1: List[int], nums2: List[int]) -> List[int]:
        n = len(nums1)
        order = sorted(range(n), key=lambda i: nums2[i])  # nums2 from its smallest value up
        res = [None] * n
        fillers = []  # numbers that beat nothing they could be matched with
        j = 0  # the smallest target not beaten yet
        for x in sorted(nums1):
            if x > nums2[order[j]]:
                res[order[j]] = x  # the smallest number that beats the smallest open target
                j += 1
            else:
                fillers.append(x)
        for i in range(n):
            if res[i] is None:
                res[i] = fillers.pop()  # the remaining positions are losses anyway
        return res
