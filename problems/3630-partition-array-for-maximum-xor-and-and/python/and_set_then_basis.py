class Solution:
    def maximizeXorAndXor(self, nums: List[int]) -> int:
        n = len(nums)
        full = (1 << n) - 1
        and_of, xor_of = [0] * (1 << n), [0] * (1 << n)  # AND (0 for empty) and XOR of each set
        for mask in range(1, full + 1):
            low = (mask & -mask).bit_length() - 1
            rest = mask & (mask - 1)
            and_of[mask] = nums[low] if rest == 0 else and_of[rest] & nums[low]
            xor_of[mask] = xor_of[rest] ^ nums[low]
        best = 0
        for b in range(full + 1):  # B: the AND part
            r = full & ~b  # the rest splits into A and C
            t = xor_of[r]
            basis = []  # linear basis of the numbers with T's bits cleared
            for i in range(n):
                if r >> i & 1:
                    v = nums[i] & ~t
                    for e in basis:
                        v = min(v, v ^ e)
                    if v:
                        basis.append(v)
            x = 0  # largest reachable XOR on those bits
            for e in sorted(basis, reverse=True):
                x = max(x, x ^ e)
            best = max(best, and_of[b] + t + 2 * x)  # XOR(A) + XOR(C) = T + 2x
        return best
