class Solution:
    def getHint(self, secret: str, guess: str) -> str:
        bulls = cows = 0
        balance = [0] * 10  # > 0: the secret has unmatched copies waiting; < 0: the guess has
        for s, g in zip(map(int, secret), map(int, guess)):
            if s == g:
                bulls += 1
                continue
            if balance[s] < 0:
                cows += 1  # an earlier guess digit was waiting for this secret digit
            if balance[g] > 0:
                cows += 1  # an earlier secret digit was waiting for this guess digit
            balance[s] += 1
            balance[g] -= 1
        return f"{bulls}A{cows}B"
