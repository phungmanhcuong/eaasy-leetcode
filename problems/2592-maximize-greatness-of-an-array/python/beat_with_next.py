class Solution:
    def maximizeGreatness(self, nums: List[int]) -> int:
        a = sorted(nums)
        beaten = 0  # how many of the smallest numbers already got a bigger partner
        for x in a:
            if x > a[beaten]:
                beaten += 1  # x is placed where the next unmatched smaller number was
        return beaten
