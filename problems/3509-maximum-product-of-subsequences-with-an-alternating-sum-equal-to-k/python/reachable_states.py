class Solution:
    def maxProduct(self, nums: List[int], k: int, limit: int) -> int:
        over = -1  # marker: product above the limit
        states = defaultdict(set)  # (alternating sum, length parity) -> reachable products
        for x in nums:
            nxt = defaultdict(set, {key: set(v) for key, v in states.items()})  # skip x
            nxt[(x, 1)].add(over if x > limit else x)  # x starts a new subsequence
            for (total, parity), prods in states.items():
                key = (total + x if parity == 0 else total - x, 1 - parity)  # even length so far: x is added
                for p in prods:
                    if x == 0:
                        q = 0  # a 0 makes any product 0
                    elif p == over or p * x > limit:
                        q = over
                    else:
                        q = p * x
                    nxt[key].add(q)
            states = nxt
        return max(states.get((k, 0), set()) | states.get((k, 1), set()) | {-1})  # the marker never wins
