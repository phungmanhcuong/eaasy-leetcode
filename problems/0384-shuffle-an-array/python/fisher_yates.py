class Solution:
    def __init__(self, nums: List[int]):
        self.original = nums[:]

    def reset(self) -> List[int]:
        return self.original[:]

    def shuffle(self) -> List[int]:
        a = self.original[:]
        for i in range(len(a) - 1):
            j = random.randrange(i, len(a))  # a random position among i..n-1 (i itself included)
            a[i], a[j] = a[j], a[i]
        return a
