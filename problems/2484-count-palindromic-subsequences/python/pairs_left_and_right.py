class Solution:
    def countPalindromes(self, s: str) -> int:
        mod = 1_000_000_007
        digits = [int(c) for c in s]
        right_pairs = [[0] * 10 for _ in range(10)]  # pairs (a, b), a before b, after the middle
        right_count = [0] * 10
        for d in reversed(digits):
            for b in range(10):
                right_pairs[d][b] += right_count[b]  # d followed later by b
            right_count[d] += 1
        left_pairs = [[0] * 10 for _ in range(10)]  # pairs (a, b), a before b, before the middle
        left_count = [0] * 10
        total = 0
        for d in digits:
            right_count[d] -= 1  # this position is no longer to the right
            for b in range(10):
                right_pairs[d][b] -= right_count[b]
            # "a b [middle] b a": a then b on the left, b then a on the right
            total += sum(left_pairs[a][b] * right_pairs[b][a] for a in range(10) for b in range(10))
            for a in range(10):
                left_pairs[a][d] += left_count[a]  # a earlier, then d
            left_count[d] += 1
        return total % mod
