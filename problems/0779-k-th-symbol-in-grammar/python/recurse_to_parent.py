class Solution:
    def kthGrammar(self, n: int, k: int) -> int:
        if n == 1:
            return 0
        parent = self.kthGrammar(n - 1, (k + 1) // 2)
        # 0 -> 01 and 1 -> 10: the left child (odd k) copies the parent, the right child (even k) flips it
        return parent if k % 2 == 1 else 1 - parent
