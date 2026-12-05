class Solution:
    def canMakePalindromeQueries(self, s: str, queries: List[List[int]]) -> List[bool]:
        n = len(s)
        m = n // 2
        A, B = s[:m], s[m:][::-1]  # position i of A must match position i of B
        pre_a = [[0] * (m + 1) for _ in range(26)]
        pre_b = [[0] * (m + 1) for _ in range(26)]
        pre_bad = [0] * (m + 1)
        for i in range(m):
            for k in range(26):
                pre_a[k][i + 1] = pre_a[k][i]
                pre_b[k][i + 1] = pre_b[k][i]
            pre_a[ord(A[i]) - 97][i + 1] += 1
            pre_b[ord(B[i]) - 97][i + 1] += 1
            pre_bad[i + 1] = pre_bad[i] + (A[i] != B[i])

        def bad(l, r):
            return pre_bad[r + 1] - pre_bad[l] if l <= r else 0

        def cnt(pre, l, r):
            return [pre[k][r + 1] - pre[k][l] if l <= r else 0 for k in range(26)]

        def check(a, b, c, d):
            lo, hi = min(a, c), max(b, d)
            if bad(0, lo - 1) or bad(hi + 1, m - 1):
                return False  # a mismatch where nothing can be moved
            if b < c or d < a:  # the two ranges are apart
                gap = (b + 1, c - 1) if b < c else (d + 1, a - 1)
                return bad(*gap) == 0 and cnt(pre_a, a, b) == cnt(pre_b, a, b) and cnt(pre_a, c, d) == cnt(pre_b, c, d)
            if a <= c and d <= b:
                return cnt(pre_a, a, b) == cnt(pre_b, a, b)  # the first range covers both
            if c <= a and b <= d:
                return cnt(pre_a, c, d) == cnt(pre_b, c, d)  # the second range covers both
            if a < c:  # a < c <= b < d
                left = [x - y for x, y in zip(cnt(pre_a, a, b), cnt(pre_b, a, c - 1))]  # A's spare letters
                right = [x - y for x, y in zip(cnt(pre_b, c, d), cnt(pre_a, b + 1, d))]  # B's spare letters
            else:  # c < a <= d < b
                left = [x - y for x, y in zip(cnt(pre_b, c, d), cnt(pre_a, c, a - 1))]
                right = [x - y for x, y in zip(cnt(pre_a, a, b), cnt(pre_b, d + 1, b))]
            return min(left) >= 0 and min(right) >= 0 and left == right

        return [check(a, b, n - 1 - d, n - 1 - c) for a, b, c, d in queries]
