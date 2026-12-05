class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        def kth(k: int) -> int:
            """The k-th smallest (k starts at 1) of both arrays together."""
            i = j = 0
            while True:
                if i == len(nums1):
                    return nums2[j + k - 1]
                if j == len(nums2):
                    return nums1[i + k - 1]
                if k == 1:
                    return min(nums1[i], nums2[j])
                step = k // 2
                ni = min(i + step, len(nums1)) - 1  # last index looked at in nums1
                nj = min(j + step, len(nums2)) - 1  # last index looked at in nums2
                if nums1[ni] <= nums2[nj]:
                    k -= ni - i + 1  # nums1[i..ni] are all among the k-1 smallest: drop them
                    i = ni + 1
                else:
                    k -= nj - j + 1
                    j = nj + 1

        total = len(nums1) + len(nums2)
        if total % 2:
            return float(kth(total // 2 + 1))
        return (kth(total // 2) + kth(total // 2 + 1)) / 2
