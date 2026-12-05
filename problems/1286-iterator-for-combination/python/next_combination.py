class CombinationIterator:
    def __init__(self, characters: str, combinationLength: int):
        self.chars = characters
        self.idx = list(range(combinationLength))  # indices of the next combination: first the first k letters
        self.has = True

    def next(self) -> str:
        result = "".join(self.chars[i] for i in self.idx)
        k, n = len(self.idx), len(self.chars)
        i = k - 1
        while i >= 0 and self.idx[i] == n - k + i:
            i -= 1  # this position is already as far right as it can go
        if i < 0:
            self.has = False  # that was the last combination
        else:
            self.idx[i] += 1
            for j in range(i + 1, k):
                self.idx[j] = self.idx[j - 1] + 1  # the positions after it restart right behind it
        return result

    def hasNext(self) -> bool:
        return self.has
