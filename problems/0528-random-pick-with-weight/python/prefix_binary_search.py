class Solution:
    def __init__(self, w: List[int]):
        self.prefix = list(accumulate(w))  # prefix[i] = w[0] + ... + w[i]

    def pickIndex(self) -> int:
        target = random.randrange(self.prefix[-1])  # 0 .. total - 1: one of the "tickets"
        return bisect_right(self.prefix, target)  # first index whose prefix sum exceeds target
