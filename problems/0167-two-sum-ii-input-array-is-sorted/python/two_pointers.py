class Solution:
    def twoSum(self, numbers: List[int], target: int) -> List[int]:
        lo, hi = 0, len(numbers) - 1
        while lo < hi:
            total = numbers[lo] + numbers[hi]
            if total == target:
                return [lo + 1, hi + 1]  # the answer is 1-indexed
            if total < target:
                lo += 1  # numbers[lo] is too small for every remaining partner
            else:
                hi -= 1  # numbers[hi] is too large for every remaining partner
        return []  # not reached: exactly one solution exists
