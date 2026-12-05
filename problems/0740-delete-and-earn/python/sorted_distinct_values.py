class Solution:
    def deleteAndEarn(self, nums: List[int]) -> int:
        count = Counter(nums)
        prev_value = None
        with_prev = without_prev = 0  # best over the values so far / before the previous one
        for v in sorted(count):
            gain = v * count[v]
            if prev_value is not None and v == prev_value + 1:
                cur = max(with_prev, without_prev + gain)  # neighbours: take this one or keep the previous
            else:
                cur = with_prev + gain  # no conflict: simply add
            without_prev, with_prev, prev_value = with_prev, cur, v
        return with_prev
