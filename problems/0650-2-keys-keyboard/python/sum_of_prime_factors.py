class Solution:
    def minSteps(self, n: int) -> int:
        steps = 0
        p = 2
        while p * p <= n:
            while n % p == 0:
                steps += p  # multiplying the length by p costs one copy and p - 1 pastes
                n //= p
            p += 1
        if n > 1:
            steps += n  # the remaining prime factor
        return steps
