class Solution:
    def findXSum(self, nums: List[int], k: int, x: int) -> List[int]:
        top, rest = [], []  # sorted lists of (count, value): the x best, and everything else
        top_sum = 0  # sum of count * value over the top list
        count = Counter()

        def remove_pair(pair) -> None:
            nonlocal top_sum
            i = bisect_left(top, pair)
            if i < len(top) and top[i] == pair:
                top.pop(i)
                top_sum -= pair[0] * pair[1]
            else:
                rest.pop(bisect_left(rest, pair))

        def change(v: int, d: int) -> None:
            nonlocal top_sum
            if count[v]:
                remove_pair((count[v], v))
            count[v] += d
            if count[v]:
                insort(rest, (count[v], v))
            while len(top) < x and rest:  # fill the top list
                pair = rest.pop()
                insort(top, pair)
                top_sum += pair[0] * pair[1]
            while rest and top and rest[-1] > top[0]:  # a better pair is waiting
                out = top.pop(0)
                top_sum -= out[0] * out[1]
                pair = rest.pop()
                insort(top, pair)
                top_sum += pair[0] * pair[1]
                insort(rest, out)

        res = []
        for i, v in enumerate(nums):
            change(v, 1)  # enters the window
            if i >= k:
                change(nums[i - k], -1)  # leaves the window
            if i >= k - 1:
                res.append(top_sum)
        return res
