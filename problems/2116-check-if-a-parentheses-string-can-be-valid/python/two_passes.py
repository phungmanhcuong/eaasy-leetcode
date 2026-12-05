class Solution:
    def canBeValid(self, s: str, locked: str) -> bool:
        if len(s) % 2:
            return False  # brackets come in pairs
        can_open = 0  # left to right: brackets that could be '(' minus locked ')'
        for c, lock in zip(s, locked):
            can_open += 1 if lock == "0" or c == "(" else -1
            if can_open < 0:
                return False  # a locked ')' has nothing to close
        can_close = 0  # right to left: brackets that could be ')' minus locked '('
        for c, lock in zip(reversed(s), reversed(locked)):
            can_close += 1 if lock == "0" or c == ")" else -1
            if can_close < 0:
                return False  # a locked '(' is never closed
        return True
