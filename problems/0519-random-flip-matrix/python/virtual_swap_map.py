class Solution:
    def __init__(self, m: int, n: int):
        self.rows = m
        self.cols = n
        self.remaining = m * n  # cells 0..remaining-1 of the virtual array are the ones not flipped yet
        self.moved = {}  # positions whose content differs from their index

    def flip(self) -> List[int]:
        i = random.randrange(self.remaining)  # a random position among the unflipped ones
        self.remaining -= 1
        cell = self.moved.get(i, i)  # the cell id stored there
        # move the last unflipped cell into position i, as a Fisher-Yates swap would
        self.moved[i] = self.moved.get(self.remaining, self.remaining)
        return [cell // self.cols, cell % self.cols]

    def reset(self) -> None:
        self.moved.clear()
        self.remaining = self.rows * self.cols
