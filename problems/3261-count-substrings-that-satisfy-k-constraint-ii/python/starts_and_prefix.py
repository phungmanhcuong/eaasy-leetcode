class Solution:
    def countKConstraintSubstrings(self, s: str, k: int, queries: List[List[int]]) -> List[int]:
        n = len(s)
        first = [0] * n  # leftmost start that works for end i (never moves left)
        pre = [0] * (n + 1)  # pre[i + 1]: sum over ends 0..i of (i - first[i] + 1)
        count = [0, 0]
        left = 0
        for i, c in enumerate(s):
            count[int(c)] += 1
            while count[0] > k and count[1] > k:
                count[int(s[left])] -= 1
                left += 1
            first[i] = left
            pre[i + 1] = pre[i] + i - left + 1
        res = []
        for l, r in queries:
            p = bisect_left(first, l, l, r + 1)  # the first end in [l, r] whose leftmost start is at least l
            length = p - l  # ends l..p-1: every start from l works
            res.append(length * (length + 1) // 2 + pre[r + 1] - pre[p])
        return res
