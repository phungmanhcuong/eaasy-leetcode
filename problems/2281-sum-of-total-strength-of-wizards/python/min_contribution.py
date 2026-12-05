class Solution:
    def totalStrength(self, strength: List[int]) -> int:
        mod = 1_000_000_007
        n = len(strength)
        prefix = list(accumulate(strength, initial=0))  # prefix[t]: sum of the first t strengths
        pp = list(accumulate(prefix, initial=0))  # pp[k]: sum of prefix[0..k-1]
        left, right = [-1] * n, [n] * n  # nearest strictly smaller on the left, smaller or equal on the right
        stack = []
        for i, x in enumerate(strength):
            while stack and strength[stack[-1]] >= x:
                right[stack.pop()] = i
            left[i] = stack[-1] if stack else -1
            stack.append(i)
        total = 0
        for i, x in enumerate(strength):
            l, r = left[i], right[i]
            # subarrays [a, b] with l < a <= i <= b < r, each summing prefix[b + 1] - prefix[a]
            sums = (pp[r + 1] - pp[i + 1]) * (i - l) - (pp[i + 1] - pp[l + 1]) * (r - i)
            total += x * sums
        return total % mod
