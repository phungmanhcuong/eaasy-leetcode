class Solution:
    def __init__(self, nums: List[int]):
        self.nums = nums

    def pick(self, target: int) -> int:
        chosen = -1
        seen = 0  # occurrences of target met so far
        for i, x in enumerate(self.nums):
            if x == target:
                seen += 1
                if random.randrange(seen) == 0:  # probability 1 / seen
                    chosen = i
        return chosen
