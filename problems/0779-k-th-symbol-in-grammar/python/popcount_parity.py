class Solution:
    def kthGrammar(self, n: int, k: int) -> int:
        return bin(k - 1).count("1") & 1  # one flip for every "right child" step on the path from the root
