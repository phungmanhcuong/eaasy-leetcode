class DataStream:
    def __init__(self, value: int, k: int):
        self.value, self.k = value, k
        self.run = 0  # how many of the latest numbers in a row equal value

    def consec(self, num: int) -> bool:
        self.run = self.run + 1 if num == self.value else 0
        return self.run >= self.k
