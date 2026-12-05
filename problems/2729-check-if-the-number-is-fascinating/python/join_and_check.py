class Solution:
    def isFascinating(self, n: int) -> bool:
        s = f"{n}{2 * n}{3 * n}"
        return sorted(s) == list("123456789")  # each of 1-9 exactly once, and nothing else
