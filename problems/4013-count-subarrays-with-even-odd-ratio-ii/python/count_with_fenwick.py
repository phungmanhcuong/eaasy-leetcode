class Solution:
    def countRatioSubarrays(self, nums: List[int], a: int, b: int) -> int:
        pre = list(accumulate((b if x % 2 == 0 else -a for x in nums), initial=0))  # even: +b, odd: -a
        ranks = {v: i + 1 for i, v in enumerate(sorted(set(pre)))}
        size = len(ranks)
        tree = [0] * (size + 1)
        count = 0
        for j, v in enumerate(pre):
            r = ranks[v]
            smaller, p = 0, r - 1  # earlier prefixes strictly smaller than v
            while p > 0:
                smaller += tree[p]
                p -= p & -p
            count += j - smaller  # earlier prefixes >= v
            p = r
            while p <= size:
                tree[p] += 1
                p += p & -p
        return count
