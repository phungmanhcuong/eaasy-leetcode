class Solution:
    def uniqueXorTriplets(self, nums: List[int]) -> int:
        n = len(nums)  # nums holds exactly 1 .. n
        return n if n <= 2 else 1 << n.bit_length()  # every value below the next power of two
