class Solution:
    def distMoney(self, money: int, children: int) -> int:
        if money < children:
            return -1  # everyone needs at least 1
        extra = money - children  # after giving everyone 1
        eights = min(extra // 7, children)  # each 7 more makes an 8
        rest = extra - 7 * eights
        if eights == children and rest > 0:
            return children - 1  # leftover money must go to someone, who then has more than 8
        if eights == children - 1 and rest == 3:
            return eights - 1  # the last child would get exactly 4, which is not allowed
        return eights
