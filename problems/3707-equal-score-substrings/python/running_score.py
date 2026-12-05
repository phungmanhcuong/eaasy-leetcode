class Solution:
    def scoreBalance(self, s: str) -> bool:
        scores = [ord(c) - 96 for c in s]  # a = 1 ... z = 26
        total, left = sum(scores), 0
        for v in scores[:-1]:  # both parts non-empty
            left += v
            if 2 * left == total:
                return True
        return False
