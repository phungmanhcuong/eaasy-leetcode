class Solution:
    def leastOpsExpressTarget(self, x: int, target: int) -> int:
        # pos: cheapest way to write the digits processed so far exactly
        # neg: cheapest way to write them as "one unit of the next power minus something" (a borrow is pending)
        pos = neg = 0
        k = 0  # index of the current power of x
        while target:
            target, digit = divmod(target, x)
            if k == 0:
                pos, neg = 2 * digit, 2 * (x - digit)  # x / x costs two operators per unit (its sign included)
            else:
                pos, neg = (
                    min(digit * k + pos, (digit + 1) * k + neg),
                    min((x - digit) * k + pos, (x - digit - 1) * k + neg),
                )
            k += 1
        # either exact, or one extra x^k (k operators) minus the pending remainder; the leading sign is free
        return min(pos, k + neg) - 1
