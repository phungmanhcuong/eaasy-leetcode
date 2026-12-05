class Solution:
    def minimumCost(self, s: str, t: str, flipCost: int, swapCost: int, crossCost: int) -> int:
        a = sum(1 for x, y in zip(s, t) if x == "0" and y == "1")  # s = 0, t = 1
        b = sum(1 for x, y in zip(s, t) if x == "1" and y == "0")  # s = 1, t = 0
        cost = min(a, b) * min(swapCost, 2 * flipCost)  # an A and a B fix each other with one swap
        left = abs(a - b)  # the same type is left over
        cost += (left // 2) * min(2 * flipCost, crossCost + swapCost)  # cross one, then swap
        return cost + (left % 2) * flipCost  # the last one is flipped
