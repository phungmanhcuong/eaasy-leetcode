class Solution:
    def reinitializePermutation(self, n: int) -> int:
        pos, steps = 1, 0
        while True:
            # the value at index p moves to 2p (p < n/2) or to 2(p - n/2) + 1 (p >= n/2)
            pos = 2 * pos if pos < n // 2 else 2 * (pos - n // 2) + 1
            steps += 1
            if pos == 1:
                return steps
