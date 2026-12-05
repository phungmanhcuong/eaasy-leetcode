class Solution:
    def hasMatch(self, s: str, p: str) -> bool:
        left, right = p.split("*")
        i = s.find(left)  # the earliest place leaves the most room after it
        return i != -1 and s.find(right, i + len(left)) != -1
