class Solution:
    def validateCoupons(self, code: List[str], businessLine: List[str], isActive: List[bool]) -> List[str]:
        order = ["electronics", "grocery", "pharmacy", "restaurant"]
        valid = lambda s: s != "" and all(c.isalnum() or c == "_" for c in s)
        keep = [(order.index(b), c) for c, b, a in zip(code, businessLine, isActive)
                if a and b in order and valid(c)]
        return [c for _, c in sorted(keep)]  # business order first, then the code
