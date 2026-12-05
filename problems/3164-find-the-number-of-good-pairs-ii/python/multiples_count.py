class Solution:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], k: int) -> int:
        have = Counter(a // k for a in nums1 if a % k == 0)  # nums1[i] / k -> how many
        top = max(have, default=0)
        total = 0
        for d, times in Counter(nums2).items():
            multiples = sum(have[v] for v in range(d, top + 1, d) if v in have)  # values that d divides
            total += multiples * times
        return total
