class Solution:
    def longestBalanced(self, s: str) -> int:
        n = len(s)
        pre = [0]  # +1 for '1', -1 for '0'
        for c in s:
            pre.append(pre[-1] + (1 if c == "1" else -1))
        ones = s.count("1")
        zeros = n - ones
        at = defaultdict(list)  # positions of each prefix value, increasing
        for i, v in enumerate(pre):
            at[v].append(i)

        def earliest(v: int, r: int, max_len: int) -> int:
            """Earliest start l (r - max_len <= l < r) with prefix value v, or r if none."""
            lst = at.get(v)
            if not lst:
                return r
            j = bisect_left(lst, r - max_len)
            return lst[j] if j < len(lst) and lst[j] < r else r

        best = 0
        for r in range(1, n + 1):
            best = max(best,
                       r - earliest(pre[r], r, r),  # already balanced
                       r - earliest(pre[r] - 2, r, 2 * zeros),  # two more 1s: swap in an outside 0
                       r - earliest(pre[r] + 2, r, 2 * ones))  # two more 0s: swap in an outside 1
        return best
