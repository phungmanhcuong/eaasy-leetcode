class Solution:
    def minMaxSubarraySum(self, nums: List[int], k: int) -> int:
        n = len(nums)

        def count(L: int, R: int, K: int) -> int:
            """Pairs (a, b) with 0 <= a < L, 0 <= b < R and a + b <= K."""
            top = min(L - 1, K)  # largest a
            full = min(top, K - R + 1)  # for a <= full, all R choices of b fit
            res, s = 0, 0
            if full >= 0:
                res += (full + 1) * R
                s = full + 1
            if s <= top:  # here b can be 0 .. K - a
                terms = top - s + 1
                res += terms * (K + 1) - (s + top) * terms // 2
            return res

        def total(sign: int) -> int:
            """Sum of the min over subarrays of length <= k (sign = -1 turns max into min)."""
            a = [sign * x for x in nums]
            left, right, stack = [0] * n, [0] * n, []
            for i in range(n):
                while stack and a[stack[-1]] >= a[i]:
                    stack.pop()
                left[i] = i - stack[-1] if stack else i + 1  # strict on the left
                stack.append(i)
            stack = []
            for i in range(n - 1, -1, -1):
                while stack and a[stack[-1]] > a[i]:
                    stack.pop()
                right[i] = stack[-1] - i if stack else n - i  # ties go to the left one
                stack.append(i)
            return sum(a[i] * count(left[i], right[i], k - 1) for i in range(n)) * sign

        return total(1) + total(-1)
