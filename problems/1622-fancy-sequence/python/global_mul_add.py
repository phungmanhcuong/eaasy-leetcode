class Fancy:
    MOD = 1_000_000_007

    def __init__(self):
        self.stored = []
        self.mul, self.add = 1, 0  # every real value = stored * mul + add  (mod p)

    def append(self, val: int) -> None:
        # undo the current rule for this new number, so applying the rule later gives back val
        self.stored.append((val - self.add) * pow(self.mul, self.MOD - 2, self.MOD) % self.MOD)

    def addAll(self, inc: int) -> None:
        self.add = (self.add + inc) % self.MOD

    def multAll(self, m: int) -> None:
        self.mul = self.mul * m % self.MOD
        self.add = self.add * m % self.MOD

    def getIndex(self, idx: int) -> int:
        if idx >= len(self.stored):
            return -1
        return (self.stored[idx] * self.mul + self.add) % self.MOD
