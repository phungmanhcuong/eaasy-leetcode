class Solution:
    def minOperations(self, nums1: List[int], nums2: List[int], k: int) -> int:
        up = down = 0
        for a, b in zip(nums1, nums2):
            d = b - a
            if d == 0:
                continue
            if k == 0 or d % k:
                return -1  # steps of k cannot close this gap
            if d > 0:
                up += d
            else:
                down -= d
        if up != down:
            return -1  # every +k is paired with a -k
        return up // k if k else 0
