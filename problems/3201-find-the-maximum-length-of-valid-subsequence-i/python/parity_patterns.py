class Solution:
    def maximumLength(self, nums: List[int]) -> int:
        even = sum(1 for x in nums if x % 2 == 0)
        odd = len(nums) - even
        alternating, last = 0, -1  # last: parity of the last number taken
        for x in nums:
            if x % 2 != last:  # take it whenever the parity switches
                alternating += 1
                last = x % 2
        return max(even, odd, alternating)
