class NumArray:
    def __init__(self, nums: List[int]):
        self.n = len(nums)
        self.nums = nums[:]  # the current values
        # tree[i] (1-based): sum of the lowbit(i) values that end at position i
        self.tree = [0] + nums
        for i in range(1, self.n + 1):  # O(n) build: push each node's total to its parent
            parent = i + (i & -i)
            if parent <= self.n:
                self.tree[parent] += self.tree[i]

    def update(self, index: int, val: int) -> None:
        delta = val - self.nums[index]
        self.nums[index] = val
        i = index + 1
        while i <= self.n:  # every node whose range contains the position
            self.tree[i] += delta
            i += i & -i

    def sumRange(self, left: int, right: int) -> int:
        return self._prefix(right + 1) - self._prefix(left)

    def _prefix(self, count: int) -> int:
        """Sum of the first `count` values."""
        total = 0
        while count > 0:  # strip the lowest set bit: at most log n ranges
            total += self.tree[count]
            count -= count & -count
        return total
