class Solution:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []
        c = list(range(1, k + 1))  # the first combination: 1, 2, ..., k
        while True:
            res.append(c[:])
            # the rightmost position that can still grow: position i may hold at most n - k + 1 + i
            i = k - 1
            while i >= 0 and c[i] == n - k + 1 + i:
                i -= 1
            if i < 0:
                return res  # that was the last combination
            c[i] += 1
            for j in range(i + 1, k):
                c[j] = c[j - 1] + 1  # everything after it restarts as small as possible
