class NumArray:
    def __init__(self, nums: List[int]):
        self.nums = nums[:]
        self.size = max(1, isqrt(len(nums)))  # length of a block, about sqrt(n)
        self.block_sum = [sum(nums[i:i + self.size]) for i in range(0, len(nums), self.size)]

    def update(self, index: int, val: int) -> None:
        self.block_sum[index // self.size] += val - self.nums[index]
        self.nums[index] = val

    def sumRange(self, left: int, right: int) -> int:
        total = 0
        i = left
        while i <= right:
            if i % self.size == 0 and i + self.size - 1 <= right:
                total += self.block_sum[i // self.size]  # a whole block lies inside the range
                i += self.size
            else:
                total += self.nums[i]  # a loose element at either end
                i += 1
        return total
