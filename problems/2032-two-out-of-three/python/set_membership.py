class Solution:
    def twoOutOfThree(self, nums1: List[int], nums2: List[int], nums3: List[int]) -> List[int]:
        count = Counter(v for nums in (nums1, nums2, nums3) for v in set(nums))  # each array counts once
        return [v for v, c in count.items() if c >= 2]
