class ATM:
    VALUE = [20, 50, 100, 200, 500]

    def __init__(self):
        self.count = [0] * 5

    def deposit(self, banknotesCount: List[int]) -> None:
        for i, c in enumerate(banknotesCount):
            self.count[i] += c

    def withdraw(self, amount: int) -> List[int]:
        take = [0] * 5
        for i in range(4, -1, -1):  # the machine always prefers larger notes
            take[i] = min(self.count[i], amount // self.VALUE[i])
            amount -= take[i] * self.VALUE[i]
        if amount:
            return [-1]  # cannot pay exactly: take nothing
        for i in range(5):
            self.count[i] -= take[i]
        return take
