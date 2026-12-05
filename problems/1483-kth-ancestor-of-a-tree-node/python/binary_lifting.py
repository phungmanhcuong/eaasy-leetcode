class TreeAncestor:
    LOG = 17  # 2^16 > 5 * 10^4

    def __init__(self, n: int, parent: List[int]):
        self.up = [parent[:]]  # up[j][v]: the ancestor 2^j steps above v (-1 if none)
        for _ in range(1, self.LOG):
            prev = self.up[-1]
            self.up.append([-1 if prev[v] == -1 else prev[prev[v]] for v in range(n)])  # two jumps of 2^(j-1)

    def getKthAncestor(self, node: int, k: int) -> int:
        if k >= 1 << self.LOG:
            return -1
        for j in range(self.LOG):
            if node == -1:
                break
            if k >> j & 1:
                node = self.up[j][node]  # k is a sum of powers of two: one jump for each set bit
        return node
