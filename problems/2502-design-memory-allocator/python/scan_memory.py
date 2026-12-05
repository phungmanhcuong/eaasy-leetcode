class Allocator:
    def __init__(self, n: int):
        self.owner = [0] * n  # which id uses each cell; 0 = free

    def allocate(self, size: int, mID: int) -> int:
        run = 0  # free cells in a row ending here
        for i, o in enumerate(self.owner):
            run = run + 1 if o == 0 else 0
            if run == size:
                start = i - size + 1  # the leftmost block that fits
                self.owner[start : i + 1] = [mID] * size
                return start
        return -1

    def freeMemory(self, mID: int) -> int:
        freed = self.owner.count(mID)
        self.owner = [0 if o == mID else o for o in self.owner]
        return freed
