class Solution:
    def __init__(self, w: List[int]):
        self.weights = w
        self.total = sum(w)

    def pickIndex(self) -> int:
        target = random.randrange(self.total)  # 0 .. total - 1
        for i, weight in enumerate(self.weights):
            if target < weight:
                return i  # the ticket falls into this index's block
            target -= weight
        return len(self.weights) - 1  # not reached
