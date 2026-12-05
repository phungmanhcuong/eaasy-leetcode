class Solution:
    def maxEqualFreq(self, nums: List[int]) -> int:
        count = Counter()  # value -> occurrences so far
        values = Counter()  # occurrences -> number of values with exactly that many
        max_count = best = 0
        for length, x in enumerate(nums, 1):
            if count[x]:
                values[count[x]] -= 1
            count[x] += 1
            values[count[x]] += 1
            max_count = max(max_count, count[x])
            if (
                max_count == 1  # all values occur once: remove any one
                or values[max_count] * max_count + 1 == length  # one extra value that occurs exactly once
                # a single value occurs max_count times, every other value max_count - 1 times
                or (values[max_count] == 1 and (max_count - 1) * (values[max_count - 1] + 1) + 1 == length)
            ):
                best = length
        return best
