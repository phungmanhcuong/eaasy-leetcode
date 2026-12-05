class Solution:
    def decode(self, encoded: List[int]) -> List[int]:
        n = len(encoded) + 1  # n is odd
        all_xor = 0
        for v in range(1, n + 1):
            all_xor ^= v  # XOR of the whole permutation
        rest_xor = 0
        for e in encoded[1::2]:
            rest_xor ^= e  # XOR of perm[1..n-1]: pairs (1,2), (3,4), ...
        perm = [all_xor ^ rest_xor]
        for e in encoded:
            perm.append(perm[-1] ^ e)
        return perm
