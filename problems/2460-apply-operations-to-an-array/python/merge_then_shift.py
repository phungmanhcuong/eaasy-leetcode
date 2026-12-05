class Solution:
    def applyOperations(self, nums: List[int]) -> List[int]:
        a = nums[:]
        for i in range(len(a) - 1):
            if a[i] == a[i + 1]:
                a[i], a[i + 1] = a[i] * 2, 0  # one step at a time, in order
        kept = [x for x in a if x]  # non-zero numbers to the front, in order
        return kept + [0] * (len(a) - len(kept))
