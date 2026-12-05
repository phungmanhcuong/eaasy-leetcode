class Solution:
    def lengthAfterTransformations(self, s: str, t: int, nums: List[int]) -> int:
        mod = 1_000_000_007

        def multiply(a, b):
            return [[sum(a[i][k] * b[k][j] for k in range(26)) % mod for j in range(26)] for i in range(26)]

        step = [[0] * 26 for _ in range(26)]  # step[c][d]: how many d's one c becomes
        for c in range(26):
            for k in range(1, nums[c] + 1):
                step[c][(c + k) % 26] += 1
        power = [[int(i == j) for j in range(26)] for i in range(26)]
        while t:  # fast squaring: step^t
            if t & 1:
                power = multiply(power, step)
            step = multiply(step, step)
            t >>= 1
        count = Counter(s)
        return sum(count[chr(97 + c)] * sum(power[c]) for c in range(26)) % mod  # what each starting letter becomes
