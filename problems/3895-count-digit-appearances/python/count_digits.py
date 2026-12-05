class Solution:
    def countDigitOccurrences(self, nums: List[int], digit: int) -> int:
        d = str(digit)
        return sum(str(x).count(d) for x in nums)
