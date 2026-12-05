class KthLargest:
    def __init__(self, k: int, nums: List[int]):
        self.k = k
        self.sorted = sorted(nums)  # ascending

    def add(self, val: int) -> int:
        insort(self.sorted, val)
        return self.sorted[-self.k]
