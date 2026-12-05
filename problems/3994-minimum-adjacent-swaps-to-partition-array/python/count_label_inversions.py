class Solution:
    def minAdjacentSwaps(self, nums: List[int], a: int, b: int) -> int:
        seen_middle = seen_high = swaps = 0
        for x in nums:
            if x < a:
                swaps += seen_middle + seen_high  # every earlier middle or high number must pass it
            elif x <= b:
                swaps += seen_high
                seen_middle += 1
            else:
                seen_high += 1
        return swaps % (10**9 + 7)
