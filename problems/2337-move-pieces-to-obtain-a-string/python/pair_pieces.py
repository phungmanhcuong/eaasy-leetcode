class Solution:
    def canChange(self, start: str, target: str) -> bool:
        a = [(c, i) for i, c in enumerate(start) if c != "_"]
        b = [(c, i) for i, c in enumerate(target) if c != "_"]
        if len(a) != len(b):
            return False
        for (c, i), (d, j) in zip(a, b):  # pieces cannot pass each other: the k-th matches the k-th
            if c != d or (c == "L" and i < j) or (c == "R" and i > j):  # L only moves left, R only right
                return False
        return True
