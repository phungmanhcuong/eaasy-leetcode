class Bitset:
    def __init__(self, size: int):
        self.size = size
        self.stored = [0] * size  # the real bit is stored[i] XOR flipped
        self.flipped = 0
        self.ones = 0  # the real number of 1s

    def fix(self, idx: int) -> None:
        if self.stored[idx] ^ self.flipped == 0:
            self.stored[idx] ^= 1
            self.ones += 1

    def unfix(self, idx: int) -> None:
        if self.stored[idx] ^ self.flipped == 1:
            self.stored[idx] ^= 1
            self.ones -= 1

    def flip(self) -> None:
        self.flipped ^= 1  # every bit changes at once
        self.ones = self.size - self.ones

    def all(self) -> bool:
        return self.ones == self.size

    def one(self) -> bool:
        return self.ones > 0

    def count(self) -> int:
        return self.ones

    def toString(self) -> str:
        return "".join("1" if b ^ self.flipped else "0" for b in self.stored)
