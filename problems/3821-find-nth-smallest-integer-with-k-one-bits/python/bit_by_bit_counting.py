class Solution:
    def nthSmallest(self, n: int, k: int) -> int:
        ans = 0
        for bit in range(49, -1, -1):
            if k == 0:
                break
            zero_here = comb(bit, k)  # numbers that keep this bit at 0 and place all k ones below it
            if n > zero_here:
                ans |= 1 << bit  # the answer is further on: this bit must be 1
                n -= zero_here
                k -= 1
        return ans
