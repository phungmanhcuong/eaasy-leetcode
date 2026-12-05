class ProductOfNumbers:
    def __init__(self):
        self.prefix = [1]  # products since the last zero

    def add(self, num: int) -> None:
        if num == 0:
            self.prefix = [1]  # any window that reaches back past this zero has product 0
        else:
            self.prefix.append(self.prefix[-1] * num)

    def getProduct(self, k: int) -> int:
        if k >= len(self.prefix):
            return 0  # the last k numbers include the zero
        return self.prefix[-1] // self.prefix[-1 - k]
