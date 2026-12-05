class Solution:
    def checkValidString(self, s: str) -> bool:
        opens, stars = [], []  # positions of unmatched '(' and of unused '*'
        for i, c in enumerate(s):
            if c == "(":
                opens.append(i)
            elif c == "*":
                stars.append(i)
            elif opens:
                opens.pop()  # prefer a real '(' for a ')': stars stay flexible
            elif stars:
                stars.pop()  # a star to the left acts as '('
            else:
                return False
        # every remaining '(' needs a star to its right acting as ')'
        while opens and stars:
            if opens.pop() > stars.pop():
                return False  # the latest star lies before this '('
        return not opens
