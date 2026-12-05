class Solution:
    def uniformArray(self, nums1: List[int]) -> bool:
        odds = [x for x in nums1 if x % 2]
        evens = [x for x in nums1 if x % 2 == 0]
        if not odds or not evens:
            return True  # already one parity
        return min(odds) < min(evens)  # every even number has a smaller odd number to subtract
