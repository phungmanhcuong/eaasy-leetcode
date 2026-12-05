class Solution:
    def minimumIncompatibility(self, nums: List[int], k: int) -> int:
        n = len(nums)
        size = n // k
        if size == 1:
            return 0  # every group is a single number
        cost = {}  # valid group (bitmask) -> max - min
        for group in combinations(range(n), size):
            values = [nums[i] for i in group]
            if len(set(values)) == size:  # no repeated value inside the group
                cost[sum(1 << i for i in group)] = max(values) - min(values)
        full = (1 << n) - 1
        best = {0: 0}  # used numbers (bitmask) -> cheapest total for those groups
        for _ in range(k):  # add one group at a time
            nxt = {}
            for used, total in best.items():
                free = [i for i in range(n) if not used >> i & 1]
                low = 1 << free[0]  # the next group must contain the lowest unused number
                for others in combinations(free[1:], size - 1):
                    group = low | sum(1 << i for i in others)
                    if group in cost:
                        key = used | group
                        value = total + cost[group]
                        if value < nxt.get(key, inf):
                            nxt[key] = value
            best = nxt
        return best.get(full, -1)
