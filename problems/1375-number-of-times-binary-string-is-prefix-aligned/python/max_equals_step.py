class Solution:
    def numTimesAllBlue(self, flips: List[int]) -> int:
        largest = count = 0
        for step, position in enumerate(flips, 1):
            largest = max(largest, position)
            count += largest == step  # step positions, none beyond step: exactly 1 .. step
        return count
