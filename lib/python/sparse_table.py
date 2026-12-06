class SparseTable:
    """Range minimum on a fixed array: O(n log n) setup, O(1) per query."""

    def __init__(self, nums):
        self.table = [list(nums)]  # table[j][i] = min of nums[i .. i + 2^j - 1]
        j = 1
        while (1 << j) <= len(nums):
            prev, half = self.table[-1], 1 << (j - 1)
            self.table.append([min(prev[i], prev[i + half]) for i in range(len(nums) - (1 << j) + 1)])
            j += 1

    def query(self, l: int, r: int):  # inclusive
        j = (r - l + 1).bit_length() - 1
        return min(self.table[j][l], self.table[j][r - (1 << j) + 1])  # two blocks that cover [l, r]
