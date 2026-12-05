class NumArray:
    def __init__(self, nums: List[int]):
        self.prefix = [0]  # prefix[i]: sum of the first i values
        for x in nums:
            self.prefix.append(self.prefix[-1] + x)

    def sumRange(self, left: int, right: int) -> int:
        return self.prefix[right + 1] - self.prefix[left]  # everything up to right, minus everything before left
