class Solution:
    def maxSubarraySum(self, nums: List[int]) -> int:
        top = max(nums)
        if top < 0:
            return top  # every sum is negative: the best is the largest single number
        n = len(nums)
        size = 1
        while size < n:
            size *= 2
        total, pre, suf, best = ([0] * (2 * size) for _ in range(4))

        def set_value(i: int, v: int) -> None:
            p = i + size
            total[p] = v
            pre[p] = suf[p] = best[p] = max(0, v)  # empty pieces allowed: the answer here is >= 0
            p //= 2
            while p:
                l, r = 2 * p, 2 * p + 1
                total[p] = total[l] + total[r]
                pre[p] = max(pre[l], total[l] + pre[r])
                suf[p] = max(suf[r], total[r] + suf[l])
                best[p] = max(best[l], best[r], suf[l] + pre[r])
                p //= 2

        for i, x in enumerate(nums):
            set_value(i, x)
        answer = best[1]  # removing nothing
        where = defaultdict(list)
        for i, x in enumerate(nums):
            if x < 0:
                where[x].append(i)
        for value, spots in where.items():
            for i in spots:
                set_value(i, 0)  # removed copies add nothing to a sum
            answer = max(answer, best[1])
            for i in spots:
                set_value(i, value)  # put them back
        return answer
