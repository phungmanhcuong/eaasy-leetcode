class FindSumPairs:
    def __init__(self, nums1: List[int], nums2: List[int]):
        self.nums1, self.nums2 = nums1, nums2
        self.freq = Counter(nums2)  # value -> how often it is in nums2

    def add(self, index: int, val: int) -> None:
        self.freq[self.nums2[index]] -= 1  # the old value leaves
        self.nums2[index] += val
        self.freq[self.nums2[index]] += 1  # the new value arrives

    def count(self, tot: int) -> int:
        return sum(self.freq[tot - x] for x in self.nums1)  # nums1 is small (at most 1000)
