class Solution:
    def __init__(self, nums: List[int]):
        self.original = nums[:]

    def reset(self) -> List[int]:
        return self.original[:]

    def shuffle(self) -> List[int]:
        # an independent random key per element; the order of the keys is a random order
        keyed = sorted((random.random(), i) for i in range(len(self.original)))
        return [self.original[i] for _, i in keyed]
