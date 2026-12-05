class Solution:
    def __init__(self, m: int, n: int):
        self.rows = m
        self.cols = n
        self.flipped = set()

    def flip(self) -> List[int]:
        while True:
            cell = random.randrange(self.rows * self.cols)
            if cell not in self.flipped:  # not flipped before: accept
                self.flipped.add(cell)
                return [cell // self.cols, cell % self.cols]

    def reset(self) -> None:
        self.flipped.clear()
