class Solution:
    def avoidFlood(self, rains: List[int]) -> List[int]:
        res = [-1] * len(rains)
        last_rain = {}  # full lake -> the day it last rained there
        dry_days = []  # dry days not used yet, in increasing order
        for i, lake in enumerate(rains):
            if lake == 0:
                dry_days.append(i)
                res[i] = 1  # a placeholder: drying any lake is allowed, even an empty one
                continue
            if lake in last_rain:
                j = bisect_right(dry_days, last_rain[lake])  # the first unused dry day after it filled up
                if j == len(dry_days):
                    return []  # nothing can save this lake
                res[dry_days.pop(j)] = lake
            last_rain[lake] = i
        return res
