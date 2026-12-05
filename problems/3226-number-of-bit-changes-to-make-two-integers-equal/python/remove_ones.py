class Solution:
    def minChanges(self, n: int, k: int) -> int:
        if n & k != k:
            return -1  # k needs a 1 bit that n does not have
        return bin(n ^ k).count("1")  # each differing bit is a 1 in n to turn off
