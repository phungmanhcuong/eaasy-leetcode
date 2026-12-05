class Solution:
    def passwordStrength(self, password: str) -> int:
        score = 0
        for c in set(password):  # each character counts once
            if c.islower():
                score += 1
            elif c.isupper():
                score += 2
            elif c.isdigit():
                score += 3
            else:
                score += 5  # one of !@#$
        return score
