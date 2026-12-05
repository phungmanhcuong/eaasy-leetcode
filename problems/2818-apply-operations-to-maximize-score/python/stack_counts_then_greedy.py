class Solution:
    def maximumScore(self, nums: List[int], k: int) -> int:
        mod = 1_000_000_007
        n = len(nums)

        def prime_score(x: int) -> int:
            s, p = 0, 2
            while p * p <= x:
                if x % p == 0:
                    s += 1
                    while x % p == 0:
                        x //= p
                p += 1
            return s + (x > 1)

        score = [prime_score(x) for x in nums]
        left, right = [-1] * n, [n] * n  # nearest >= on the left, nearest > on the right
        stack = []
        for i in range(n):
            while stack and score[stack[-1]] < score[i]:
                right[stack.pop()] = i
            left[i] = stack[-1] if stack else -1  # ties go to the left
            stack.append(i)
        result = 1
        for i in sorted(range(n), key=lambda i: -nums[i]):  # biggest numbers first
            use = min((i - left[i]) * (right[i] - i), k)  # subarrays where nums[i] is chosen
            result = result * pow(nums[i], use, mod) % mod
            k -= use
            if k == 0:
                break
        return result
