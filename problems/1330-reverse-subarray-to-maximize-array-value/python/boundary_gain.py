class Solution:
    def maxValueAfterReverse(self, nums: List[int]) -> int:
        n = len(nums)
        pairs = list(zip(nums, nums[1:]))
        base = sum(abs(a - b) for a, b in pairs)
        if n < 2:
            return base
        gain = 0
        # reversing a part that starts at index 0 or ends at index n - 1 changes only one pair
        for i, (a, b) in enumerate(pairs):
            gain = max(gain, abs(nums[0] - b) - abs(a - b), abs(nums[-1] - a) - abs(a - b))
        # reversing a part in the middle changes two pairs; the best case is
        # 2 * (largest "smaller value of a pair" - smallest "larger value of a pair")
        gain = max(gain, 2 * (max(min(a, b) for a, b in pairs) - min(max(a, b) for a, b in pairs)))
        return base + gain
