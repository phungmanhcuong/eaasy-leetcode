class CombinationIterator:
    def __init__(self, characters: str, combinationLength: int):
        # itertools.combinations yields them in lexicographic order for sorted input
        self.all = ["".join(c) for c in combinations(characters, combinationLength)]
        self.pos = 0

    def next(self) -> str:
        self.pos += 1
        return self.all[self.pos - 1]

    def hasNext(self) -> bool:
        return self.pos < len(self.all)
