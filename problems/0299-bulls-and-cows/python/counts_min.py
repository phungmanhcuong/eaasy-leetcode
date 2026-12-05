class Solution:
    def getHint(self, secret: str, guess: str) -> str:
        bulls = sum(s == g for s, g in zip(secret, guess))
        # the multiset intersection counts every common digit, bulls included
        common = sum((Counter(secret) & Counter(guess)).values())
        return f"{bulls}A{common - bulls}B"
