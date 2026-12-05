class Solution:
    def checkValidString(self, s: str) -> bool:
        lo = hi = 0  # fewest / most open brackets possible so far
        for c in s:
            if c == "(":
                lo += 1
                hi += 1
            elif c == ")":
                lo -= 1
                hi -= 1
            else:
                lo -= 1  # star as ')'
                hi += 1  # star as '('
            if hi < 0:
                return False  # even with every star as '(' there is a ')' without a partner
            lo = max(lo, 0)  # a negative count is not a valid choice: treat that star as empty instead
        return lo == 0  # zero open brackets must be among the possibilities
