class Solution:
    def isPossibleToRearrange(self, s: str, t: str, k: int) -> bool:
        size = len(s) // k
        blocks = lambda x: Counter(x[i:i + size] for i in range(0, len(x), size))
        return blocks(s) == blocks(t)  # the same blocks, counted with repeats
