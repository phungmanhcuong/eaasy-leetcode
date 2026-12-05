class MagicDictionary:
    def __init__(self):
        self.by_length = defaultdict(list)

    def buildDict(self, dictionary: List[str]) -> None:
        for word in dictionary:
            self.by_length[len(word)].append(word)

    def search(self, searchWord: str) -> bool:
        for word in self.by_length[len(searchWord)]:
            if sum(a != b for a, b in zip(word, searchWord)) == 1:
                return True  # exactly one letter differs
        return False
