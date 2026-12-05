class Solution:
    def minLengthAfterRemovals(self, nums: List[int]) -> int:
        n = len(nums)
        most = max(Counter(nums).values())  # size of the biggest group of equal numbers
        if 2 * most > n:
            return 2 * most - n  # the extra copies of the big group have no partner
        return n % 2  # everything pairs up, except one number if n is odd
